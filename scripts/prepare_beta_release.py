#!/usr/bin/env python3
"""Validate a built Morphe patch bundle and stage public release artifacts."""

from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import zipfile
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BETA_VERSION = re.compile(r"^\d+\.\d+\.\d+-beta\.[1-9]\d*$")
STABLE_VERSION = re.compile(r"^\d+\.\d+\.\d+$")
REQUIRED_EXTENSIONS = ("extensions/extension.mpe", "extensions/privacy.mpe")


def classify_version(version: str) -> tuple[bool, str]:
    """Return (is_prerelease, channel) or raise ValueError for unsupported versions."""
    if BETA_VERSION.fullmatch(version):
        return True, "beta"
    if STABLE_VERSION.fullmatch(version):
        return False, "stable"
    raise ValueError("Only explicit X.Y.Z or X.Y.Z-beta.N versions may be published")


def bundle_manifest(path: Path) -> dict[str, str]:
    with zipfile.ZipFile(path) as archive:
        if archive.testzip() is not None:
            raise ValueError("Patch bundle ZIP integrity check failed")
        names = set(archive.namelist())
        if "classes.dex" not in names:
            raise ValueError("Patch bundle has no Android DEX")
        missing_ext = [ext for ext in REQUIRED_EXTENSIONS if ext not in names]
        if missing_ext:
            raise ValueError(f"Patch bundle is missing required extensions: {', '.join(missing_ext)}")
        raw = archive.read("META-INF/MANIFEST.MF")
    # JAR manifests fold at byte boundaries, including inside a UTF-8 character.
    # Join continuation bytes before decoding the header values.
    unfolded = re.sub(rb"(?:\r\n|\n|\r) ", b"", raw).decode("utf-8")
    return dict(line.split(": ", 1) for line in unfolded.splitlines() if ": " in line)


def validate_bundle(path: Path, version: str, patch_list: dict) -> dict[str, str]:
    classify_version(version)
    manifest = bundle_manifest(path)
    if manifest.get("Version") != version or patch_list.get("version") != version:
        raise ValueError("Gradle, bundle and patch-list versions must agree")
    patches = patch_list.get("patches")
    if not patches:
        raise ValueError("Patch list is empty")
    identities = [patch.get("id") for patch in patches]
    if not all(identities) or len(identities) != len(set(identities)):
        raise ValueError("Patch identities must be present and unique")
    return manifest


def source_timestamp(root: Path, source_sha: str) -> str:
    epoch = os.environ.get("SOURCE_DATE_EPOCH") or subprocess.check_output(
        ["git", "show", "-s", "--format=%ct", source_sha], cwd=root, text=True,
    ).strip()
    if not re.fullmatch(r"[0-9]+", epoch):
        raise ValueError("Invalid source commit timestamp")
    # Morphe ReleaseAsset uses LocalDateTime.parse and interprets that value as
    # UTC. Keep the source instant, but encode ISO_LOCAL_DATE_TIME without Z or
    # an offset; otherwise the feed manifest is rejected by the client.
    return datetime.fromtimestamp(int(epoch), timezone.utc).replace(tzinfo=None).isoformat(timespec="seconds")


def build_sbom(
    *,
    repository: str,
    version: str,
    bundle_name: str,
    bundle_sha256: str,
    patcher_version: str | None,
    created_at: str,
    source_sha: str,
) -> dict:
    components = []
    if patcher_version:
        components.append({
            "type": "library",
            "name": "morphe-patcher",
            "group": "io.github.morpheapp",
            "version": patcher_version,
            "purl": f"pkg:maven/io.github.morpheapp/morphe-patcher@{patcher_version}",
        })
    for ext_path in REQUIRED_EXTENSIONS:
        components.append({
            "type": "library",
            "name": Path(ext_path).stem,
            "group": "app.ru_apps.extensions",
            "version": version,
        })
    return {
        "bomFormat": "CycloneDX",
        "specVersion": "1.5",
        "version": 1,
        "metadata": {
            "timestamp": f"{created_at}Z",
            "component": {
                "type": "application",
                "name": bundle_name,
                "version": version,
                "licenses": [{"license": {"id": "GPL-3.0-only"}}],
                "hashes": [{"alg": "SHA-256", "content": bundle_sha256}],
                "externalReferences": [
                    {"type": "vcs", "url": f"https://github.com/{repository}/commit/{source_sha}"},
                ],
            },
        },
        "components": components,
    }


def prepare(output: Path, root: Path = ROOT) -> dict:
    match = re.search(r"(?m)^version\s*=\s*(\S+)\s*$", (root / "gradle.properties").read_text(encoding="utf-8"))
    if match is None:
        raise ValueError("Missing Gradle version")
    version = match.group(1)
    is_prerelease, channel = classify_version(version)
    bundle = root / "patches/build/libs" / f"patches-{version}.mpp"
    patch_list_path = root / "patches-list.json"
    patch_list = json.loads(patch_list_path.read_text(encoding="utf-8"))
    manifest = validate_bundle(bundle, version, patch_list)
    repository = os.environ.get("GITHUB_REPOSITORY", "Basil-AS/ru-apps-patches")
    source_sha = os.environ.get("SOURCE_SHA", "")
    if not re.fullmatch(r"[0-9a-f]{40}", source_sha):
        raise ValueError("SOURCE_SHA must identify the exact tested source commit")
    output.mkdir(parents=True, exist_ok=True)
    if any(output.iterdir()):
        raise ValueError("Output directory must be empty")
    digest = hashlib.sha256(bundle.read_bytes()).hexdigest()
    created_at = source_timestamp(root, source_sha)
    description = (
        "BETA — экспериментальный набор патчей Morphe 2.x. Установка, запуск и работа приложений требуют отдельной проверки."
        if is_prerelease
        else "Стабильный релиз набора патчей Morphe 2.x. См. beta-status.md и SHA256SUMS.txt."
    )
    metadata = {
        "version": version,
        "created_at": created_at,
        "download_url": f"https://github.com/{repository}/releases/download/v{version}/{bundle.name}",
        "signature_download_url": "",
        "description": description,
        "prerelease": is_prerelease,
        "channel": channel,
        "sha256": digest,
        "source_commit": source_sha,
        "patcher_version": manifest.get("Patcher-Version"),
        "page_url": f"https://github.com/{repository}/releases/tag/v{version}",
    }
    sbom = build_sbom(
        repository=repository,
        version=version,
        bundle_name=bundle.name,
        bundle_sha256=digest,
        patcher_version=manifest.get("Patcher-Version"),
        created_at=created_at,
        source_sha=source_sha,
    )
    shutil.copyfile(bundle, output / bundle.name)
    shutil.copyfile(patch_list_path, output / "patches-list.json")
    shutil.copyfile(root / "docs/ru/beta-status.md", output / "beta-status.md")
    (output / "patches-bundle.json").write_text(
        json.dumps(metadata, ensure_ascii=False, indent=2) + "\n", encoding="utf-8",
    )
    (output / "sbom.cdx.json").write_text(
        json.dumps(sbom, ensure_ascii=False, indent=2) + "\n", encoding="utf-8",
    )
    names = sorted(file.name for file in output.iterdir())
    (output / "SHA256SUMS.txt").write_text(
        "".join(f"{hashlib.sha256((output / name).read_bytes()).hexdigest()}  {name}\n" for name in names),
        encoding="utf-8",
    )
    print(f"Prepared {version} ({channel}): {len(patch_list['patches'])} patch definitions")
    return metadata


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    prepare(args.output)


if __name__ == "__main__":
    main()
