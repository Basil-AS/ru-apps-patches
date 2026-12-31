#!/usr/bin/env python3
"""Publish a verified beta or stable release artifact; never publish APKs."""

from __future__ import annotations

import argparse
import base64
import hashlib
import json
import os
import re
import subprocess
import tempfile
from pathlib import Path

from prepare_beta_release import classify_version


def gh(*args: str, payload: dict | None = None) -> str:
    command = ["gh", *args]
    result = subprocess.run(
        command + (["--input", "-"] if payload is not None else []),
        input=json.dumps(payload) if payload is not None else None,
        text=True, capture_output=True, check=True,
    )
    return result.stdout


def api(path: str, payload: dict | None = None, method: str | None = None) -> dict:
    args = ["api", path]
    if method:
        args += ["--method", method]
    return json.loads(gh(*args, payload=payload))


def tag_commit(repository: str, tag: str) -> str | None:
    try:
        obj = api(f"repos/{repository}/git/ref/tags/{tag}")["object"]
    except subprocess.CalledProcessError as exc:
        if "HTTP 404" in (exc.stderr or ""):
            return None
        raise
    # Annotated tags can point at another tag. Reject non-commit or excessive chains.
    for _ in range(10):
        if obj["type"] == "commit":
            return obj["sha"]
        if obj["type"] != "tag":
            break
        obj = api(f"repos/{repository}/git/tags/{obj['sha']}")["object"]
    raise ValueError("Release tag does not resolve to a commit")


def ensure_source_tag(repository: str, tag: str, source_sha: str) -> None:
    commit = tag_commit(repository, tag)
    if commit is None:
        api(f"repos/{repository}/git/refs", {"ref": f"refs/tags/{tag}", "sha": source_sha}, method="POST")
        commit = tag_commit(repository, tag)
    if commit != source_sha:
        raise ValueError("Release tag does not point to the tested source commit; bump the version")


def view_release(repository: str, tag: str) -> dict | None:
    try:
        raw = gh("release", "view", tag, "--repo", repository, "--json", "isDraft,isPrerelease,assets")
    except subprocess.CalledProcessError as exc:
        stderr = (exc.stderr or "").lower()
        if "not found" in stderr or "http 404" in stderr:
            return None
        raise
    return json.loads(raw)


def checked_assets(directory: Path, source_sha: str) -> tuple[dict, list[Path]]:
    metadata = json.loads((directory / "patches-bundle.json").read_text(encoding="utf-8"))
    version = metadata.get("version", "")
    is_prerelease, channel = classify_version(version)
    if metadata.get("prerelease") is not is_prerelease:
        raise ValueError("Metadata prerelease flag does not match version format")
    if metadata.get("channel") not in (None, channel):
        raise ValueError("Metadata channel does not match version format")
    if metadata.get("source_commit") != source_sha:
        raise ValueError("Artifact does not belong to this tested source commit")
    expected = {
        f"patches-{version}.mpp",
        "patches-list.json",
        "patches-bundle.json",
        "beta-status.md",
        "sbom.cdx.json",
        "SHA256SUMS.txt",
    }
    actual = {file.name for file in directory.iterdir()}
    if actual != expected:
        raise ValueError("Public artifact allowlist mismatch; APKs and unrelated files cannot be published")
    checksums = {}
    for line in (directory / "SHA256SUMS.txt").read_text(encoding="utf-8").splitlines():
        digest, name = line.split("  ", 1)
        if name not in expected - {"SHA256SUMS.txt"} or name in checksums:
            raise ValueError("Unexpected checksum entry")
        if not re.fullmatch(r"[0-9a-f]{64}", digest):
            raise ValueError("Invalid checksum")
        checksums[name] = digest
    if set(checksums) != expected - {"SHA256SUMS.txt"}:
        raise ValueError("Missing checksum entry")
    for name, digest in checksums.items():
        if hashlib.sha256((directory / name).read_bytes()).hexdigest() != digest:
            raise ValueError(f"Checksum mismatch: {name}")
    if metadata["sha256"] != checksums[f"patches-{version}.mpp"]:
        raise ValueError("Bundle checksum disagrees with feed")
    return metadata, [directory / name for name in sorted(expected)]


def update_feed(repository: str, branch: str, metadata: dict) -> None:
    path = f"repos/{repository}/contents/patches-bundle.json"
    current = api(f"{path}?ref={branch}")
    content = json.dumps(metadata, ensure_ascii=False, indent=2) + "\n"
    if base64.b64decode(current["content"]).decode("utf-8") == content:
        return
    channel = "beta" if metadata.get("prerelease") else "stable"
    api(path, {
        "message": f"chore: publish {metadata['version']} {channel} feed [skip ci]",
        "branch": branch,
        "sha": current["sha"],
        "content": base64.b64encode(content.encode("utf-8")).decode("ascii"),
    }, method="PUT")


def build_release_notes(tag: str, metadata: dict, source_sha: str) -> str:
    is_prerelease = bool(metadata.get("prerelease"))
    title_suffix = " (beta)" if is_prerelease else ""
    channel_note = (
        "Экспериментальный pre-release для **Morphe 2.x**. "
        "В настройках источника Morphe включите **Pre-release patches** и обновите каталог."
        if is_prerelease
        else "Стабильный релиз для **Morphe 2.x**."
    )
    return (
        f"# {tag}{title_suffix}\n\n"
        f"{channel_note}\n\n"
        "## Состав релиза\n"
        f"- `{Path(metadata['download_url']).name}` — бандл патчей и расширений (SHA-256: `{metadata['sha256']}`)\n"
        "- `patches-list.json` — машиночитаемый каталог патчей и совместимости\n"
        "- `beta-status.md` — честный статус проверок на устройствах\n"
        "- `sbom.cdx.json` — CycloneDX 1.5 SBOM\n"
        "- `SHA256SUMS.txt` — контрольные суммы всех артефактов\n\n"
        "## Метаданные сборки\n"
        f"- Исходный коммит: `{source_sha}`\n"
        f"- Morphe Patcher: `{metadata.get('patcher_version') or 'unknown'}`\n\n"
        "Публикуются только код патчей, метаданные, SBOM и контрольные суммы. "
        "APK, ключи подписи и персональные логи не распространяются.\n"
    )


def publish(directory: Path) -> None:
    repository = os.environ["GITHUB_REPOSITORY"]
    source_sha = os.environ["SOURCE_SHA"]
    ref = os.environ.get("GITHUB_REF", "")
    if not re.fullmatch(r"[0-9a-f]{40}", source_sha):
        raise ValueError("SOURCE_SHA must be a full commit SHA")

    metadata, assets = checked_assets(directory, source_sha)
    version = metadata["version"]
    is_prerelease, channel = classify_version(version)

    if is_prerelease and ref != "refs/heads/beta":
        raise ValueError("Beta prereleases may only be published from refs/heads/beta")
    if not is_prerelease and ref != "refs/heads/main":
        raise ValueError("Stable releases may only be published from refs/heads/main")

    tag = "v" + version
    ensure_source_tag(repository, tag, source_sha)
    release = view_release(repository, tag)

    with tempfile.TemporaryDirectory() as temp:
        temp_path = Path(temp)
        notes = temp_path / "release-notes.md"
        notes.write_text(build_release_notes(tag, metadata, source_sha), encoding="utf-8")

        if release is not None:
            if bool(release["isPrerelease"]) != is_prerelease:
                raise ValueError("Existing release belongs to a different channel; bump the version")
            if release["isDraft"]:
                gh("release", "upload", tag, *map(str, assets), "--repo", repository, "--clobber")
            else:
                expected_names = {asset.name for asset in assets}
                if {asset["name"] for asset in release["assets"]} != expected_names:
                    raise ValueError("Published release assets do not match the public allowlist")
                published = temp_path / "published"
                published.mkdir()
                patterns = [value for name in sorted(expected_names) for value in ("--pattern", name)]
                gh("release", "download", tag, "--repo", repository, *patterns, "--dir", str(published))
                metadata, _ = checked_assets(published, source_sha)
                if metadata["version"] != version:
                    raise ValueError("Published metadata version does not match the release tag")
        else:
            title = f"{tag} (beta)" if is_prerelease else tag
            create_args = [
                "release", "create", tag, *map(str, assets), "--repo", repository,
                "--verify-tag", "--target", source_sha, "--title", title,
                "--notes-file", str(notes), "--draft",
                "--prerelease" if is_prerelease else "--prerelease=false",
                "--latest=false" if is_prerelease else "--latest",
            ]
            gh(*create_args)

        gh(
            "release", "edit", tag, "--repo", repository,
            "--draft=false",
            "--prerelease" if is_prerelease else "--prerelease=false",
            "--latest=false" if is_prerelease else "--latest",
        )

    feed_branch = "dev" if is_prerelease else "main"
    update_feed(repository, feed_branch, metadata)
    print(f"Published {tag} ({channel}); updated {feed_branch} feed; no APK assets published")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--artifacts", type=Path, required=True)
    publish(parser.parse_args().artifacts)


if __name__ == "__main__":
    main()
