import json
import tempfile
import unittest
import zipfile
from pathlib import Path

from prepare_beta_release import validate_bundle
from publish_beta_release import checked_assets


class BetaReleaseTests(unittest.TestCase):
    def test_stable_version_is_never_publishable(self):
        with self.assertRaisesRegex(ValueError, "Only explicit"):
            validate_bundle(Path("does-not-exist"), "1.5.0", {})

    def test_bundle_manifest_must_match_metadata(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp) / "test.mpp"
            with zipfile.ZipFile(path, "w") as archive:
                archive.writestr("META-INF/MANIFEST.MF", "Manifest-Version: 1.0\nVersion: 1.4.0\n")
                archive.writestr("classes.dex", b"fixture")
            with self.assertRaisesRegex(ValueError, "versions must agree"):
                validate_bundle(path, "1.5.0-beta.1", {"version": "1.5.0-beta.1", "patches": [{"id": "one"}]})

    def test_release_allowlist_rejects_apk_even_with_valid_beta_metadata(self):
        with tempfile.TemporaryDirectory() as temp:
            directory = Path(temp)
            (directory / "patches-bundle.json").write_text(json.dumps({
                "version": "1.5.0-beta.1", "prerelease": True, "source_commit": "a" * 40,
            }))
            (directory / "private.apk").write_bytes(b"not for publication")
            with self.assertRaisesRegex(ValueError, "allowlist"):
                checked_assets(directory, "a" * 40)

    def test_artifact_from_another_commit_is_not_published(self):
        with tempfile.TemporaryDirectory() as temp:
            directory = Path(temp)
            (directory / "patches-bundle.json").write_text(json.dumps({
                "version": "1.5.0-beta.1", "prerelease": True, "source_commit": "b" * 40,
            }))
            with self.assertRaisesRegex(ValueError, "tested source commit"):
                checked_assets(directory, "a" * 40)


if __name__ == "__main__":
    unittest.main()
