import contextlib
import io
import json
import os
import subprocess
import tempfile
import unittest
import zipfile
from pathlib import Path
from unittest import mock

from prepare_beta_release import (
    build_sbom,
    classify_version,
    source_timestamp,
    validate_bundle,
)
from publish_beta_release import checked_assets, ensure_source_tag, publish, tag_commit


def write_test_bundle(path: Path, manifest_content: str | bytes, include_extensions: bool = True) -> None:
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("META-INF/MANIFEST.MF", manifest_content)
        archive.writestr("classes.dex", b"fixture")
        if include_extensions:
            archive.writestr("extensions/extension.mpe", b"ext")
            archive.writestr("extensions/privacy.mpe", b"priv")


class BetaReleaseTests(unittest.TestCase):
    def test_classify_version_supports_beta_and_stable_only(self):
        self.assertEqual((True, "beta"), classify_version("2.0.0-beta.1"))
        self.assertEqual((False, "stable"), classify_version("2.0.0"))
        for bad in ("2.0.0-SNAPSHOT", "2.0", "2.0.0-beta.0", "v2.0.0"):
            with self.subTest(bad=bad), self.assertRaisesRegex(ValueError, "Only explicit"):
                classify_version(bad)

    def test_bundle_must_include_required_extensions(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "test.mpp"
            write_test_bundle(path, "Manifest-Version: 1.0\nVersion: 2.0.0-beta.1\n", include_extensions=False)
            with self.assertRaisesRegex(ValueError, "required extensions"):
                validate_bundle(path, "2.0.0-beta.1", {"version": "2.0.0-beta.1", "patches": [{"id": "one"}]})

    def test_bundle_manifest_must_match_metadata(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "test.mpp"
            write_test_bundle(path, "Manifest-Version: 1.0\nVersion: 1.4.0\n")
            with self.assertRaisesRegex(ValueError, "versions must agree"):
                validate_bundle(path, "2.0.0-beta.1", {"version": "2.0.0-beta.1", "patches": [{"id": "one"}]})

    def test_manifest_fold_inside_multibyte_character_is_decoded_after_unfolding(self):
        value = "x" * 58 + "Патчи"
        header = ("Description: " + value).encode("utf-8")
        with self.assertRaises(UnicodeDecodeError):
            header[:72].decode("utf-8")
        manifest = (b"Manifest-Version: 1.0\r\n" + header[:72] + b"\r\n " + header[72:]
                    + b"\r\nVersion: 2.0.0-beta.1\r\n\r\n")
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "test.mpp"
            write_test_bundle(path, manifest)
            result = validate_bundle(path, "2.0.0-beta.1", {
                "version": "2.0.0-beta.1", "patches": [{"id": "example:patch"}],
            })
        self.assertEqual(value, result["Description"])

    def test_build_sbom_contains_cyclonedx_metadata_and_extensions(self):
        sbom = build_sbom(
            repository="owner/repo",
            version="2.0.0-beta.1",
            bundle_name="patches-2.0.0-beta.1.mpp",
            bundle_sha256="c" * 64,
            patcher_version="2.9.2",
            created_at="2026-12-29T00:00:00",
            source_sha="a" * 40,
        )
        self.assertEqual("CycloneDX", sbom["bomFormat"])
        self.assertEqual("1.5", sbom["specVersion"])
        names = [item["name"] for item in sbom["components"]]
        self.assertIn("morphe-patcher", names)
        self.assertIn("extension", names)
        self.assertIn("privacy", names)

    def test_release_allowlist_rejects_apk_even_with_valid_beta_metadata(self):
        with tempfile.TemporaryDirectory() as temp:
            directory = Path(temp)
            (directory / "patches-bundle.json").write_text(json.dumps({
                "version": "2.0.0-beta.1", "prerelease": True, "channel": "beta", "source_commit": "a" * 40,
            }))
            (directory / "private.apk").write_bytes(b"not for publication")
            with self.assertRaisesRegex(ValueError, "allowlist"):
                checked_assets(directory, "a" * 40)

    def test_artifact_from_another_commit_is_not_published(self):
        with tempfile.TemporaryDirectory() as temp:
            directory = Path(temp)
            (directory / "patches-bundle.json").write_text(json.dumps({
                "version": "2.0.0-beta.1", "prerelease": True, "channel": "beta", "source_commit": "b" * 40,
            }))
            with self.assertRaisesRegex(ValueError, "tested source commit"):
                checked_assets(directory, "a" * 40)


class ReleaseRecoveryTests(unittest.TestCase):
    def test_created_at_uses_source_commit_time_not_wall_clock(self):
        with mock.patch.dict(os.environ, {}, clear=True), \
             mock.patch("prepare_beta_release.subprocess.check_output", return_value="1796212800\n") as git:
            first = source_timestamp(Path("."), "a" * 40)
            second = source_timestamp(Path("."), "a" * 40)
        self.assertEqual(first, second)
        self.assertEqual("2026-12-02T12:00:00", first)
        self.assertIn("a" * 40, git.call_args.args[0])

    def test_created_at_matches_morphe_java_local_datetime_parser(self):
        with mock.patch.dict(os.environ, {"SOURCE_DATE_EPOCH": "1796234034"}, clear=True):
            generated = source_timestamp(Path("."), "a" * 40)
        fixture = Path(__file__).with_name("fixtures") / "MorpheTimestampContract.java"
        for value, accepted in ((generated, True), ("2026-12-02T17:53:54Z", False)):
            with self.subTest(value=value):
                result = subprocess.run(
                    ["java", "-Duser.timezone=Pacific/Honolulu", str(fixture), value],
                    text=True, capture_output=True, timeout=45,
                )
                if accepted:
                    self.assertEqual(0, result.returncode, result.stderr)
                    epochs = [line for line in result.stdout.splitlines() if line.isdigit()]
                    self.assertEqual(["1796234034000"], epochs)
                else:
                    self.assertNotEqual(0, result.returncode)
                    self.assertIn("java.time.format.DateTimeParseException", result.stderr)

    def test_annotated_tag_is_peeled_to_real_commit(self):
        with mock.patch("publish_beta_release.api", side_effect=[
            {"object": {"type": "tag", "sha": "b" * 40}},
            {"object": {"type": "commit", "sha": "a" * 40}},
        ]):
            self.assertEqual("a" * 40, tag_commit("owner/repo", "v2.0.0-beta.1"))

    def test_existing_tag_pointing_elsewhere_cannot_be_reused(self):
        with mock.patch("publish_beta_release.tag_commit", return_value="b" * 40), \
             mock.patch("publish_beta_release.api") as api, \
             self.assertRaisesRegex(ValueError, "tested source commit"):
            ensure_source_tag("owner/repo", "v2.0.0-beta.1", "a" * 40)
        api.assert_not_called()

    def test_missing_tag_is_created_at_exact_tested_commit_and_rechecked(self):
        with mock.patch("publish_beta_release.tag_commit", side_effect=[None, "a" * 40]), \
             mock.patch("publish_beta_release.api") as api:
            ensure_source_tag("owner/repo", "v2.0.0-beta.1", "a" * 40)
        self.assertEqual({"ref": "refs/tags/v2.0.0-beta.1", "sha": "a" * 40}, api.call_args.args[1])

    def test_full_retry_keeps_published_bytes_and_updates_dev_feed_only(self):
        candidate = {
            "version": "2.0.0-beta.1", "prerelease": True, "channel": "beta",
            "sha256": "new-build-hash", "source_commit": "a" * 40,
            "download_url": "https://github.com/owner/repo/releases/download/v2.0.0-beta.1/patches-2.0.0-beta.1.mpp",
        }
        published = {**candidate, "sha256": "already-published-hash"}
        names = [
            "patches-2.0.0-beta.1.mpp", "patches-list.json", "patches-bundle.json",
            "beta-status.md", "sbom.cdx.json", "SHA256SUMS.txt",
        ]
        calls = []

        def fake_gh(*args, **kwargs):
            calls.append(args)
            if args[:2] == ("release", "view"):
                return json.dumps({
                    "isDraft": False, "isPrerelease": True,
                    "assets": [{"name": name} for name in names],
                })
            return ""

        with tempfile.TemporaryDirectory() as temp:
            directory = Path(temp)
            (directory / "beta-status.md").write_text("Runtime unverified")
            assets = [directory / name for name in names]
            with mock.patch.dict(os.environ, {"GITHUB_REPOSITORY": "owner/repo",
                                              "SOURCE_SHA": "a" * 40, "GITHUB_REF": "refs/heads/beta"}), \
                 mock.patch("publish_beta_release.checked_assets", side_effect=[(candidate, assets), (published, assets)]), \
                 mock.patch("publish_beta_release.ensure_source_tag") as source_tag, \
                 mock.patch("publish_beta_release.gh", side_effect=fake_gh), \
                 mock.patch("publish_beta_release.update_feed") as feed:
                with contextlib.redirect_stdout(io.StringIO()):
                    publish(directory)
            source_tag.assert_called_once_with("owner/repo", "v2.0.0-beta.1", "a" * 40)
            self.assertEqual(["dev"], [call.args[1] for call in feed.call_args_list])
            self.assertEqual(published, feed.call_args_list[0].args[2])
            self.assertFalse(any(args[:2] in (("release", "upload"), ("release", "create")) for args in calls))


if __name__ == "__main__":
    unittest.main()
