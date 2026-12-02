#!/usr/bin/env python3
"""Compare resolved resource values in source split APKs and one output APK.

Read-only audit, tested with androguard==4.1.4. This reports differences; it does
not declare them safe or establish whether an application starts on Android.
The output can contain application strings, so review it before publishing.
"""

from __future__ import annotations

import argparse
import hashlib
import json
from pathlib import Path
import zipfile

from loguru import logger

logger.disable("androguard")

from androguard.core.axml import ARSCParser, ARSCResTableConfig  # noqa: E402


def preserve_full_configuration_identity() -> None:
    """Prevent androguard from merging script/variant-distinct resource values.

    In androguard 4.1.4, the parser's resource_values dictionary relies on a
    configuration equality tuple that omits localeScript, localeVariant and
    extension bytes. Adding those fields only after parsing is too late: entries
    have already overwritten one another. Apply this process-local change first.
    Trailing zero extension bytes carry no additional configuration value.
    """
    original_tuple = ARSCResTableConfig._get_tuple

    def full_tuple(config):
        return original_tuple(config) + tuple(
            getattr(config, field, b"").rstrip(b"\0")
            for field in ("localeScript", "localeVariant", "padding")
        )

    ARSCResTableConfig._get_tuple = full_tuple


def typed_value(reference) -> list:
    value_type = reference.get_data_type()
    # String-pool indexes change during a merge; compare the actual string.
    value = reference.get_data_value() if value_type == 3 else reference.get_data()
    return [value_type, value]


def resource_entries(path: Path) -> dict:
    with zipfile.ZipFile(path) as archive:
        if "resources.arsc" not in archive.namelist():
            return {}
        table = ARSCParser(archive.read("resources.arsc"))
    table._analyse()

    entries = {}
    for resource_id, configurations in table.resource_values.items():
        for config, entry in configurations.items():
            if entry.is_complex():
                value = [
                    "bag",
                    entry.item.id_parent,
                    [[key, typed_value(item)] for key, item in entry.item.items],
                ]
            elif entry.is_compact():
                scalar = (
                    entry.parent.stringpool_main.getString(entry.data)
                    if entry.datatype == 3
                    else entry.data
                )
                value = ["scalar", entry.datatype, scalar]
            else:
                value = ["scalar", *typed_value(entry.key)]

            key = (
                f"{resource_id:08x}|{config.get_qualifier()}|"
                f"{config._get_tuple()!r}"
            )
            entries[key] = {"name": entry.get_value(), "value": value}
    return entries


def identity(path: Path) -> dict:
    with path.open("rb") as source:
        digest = hashlib.file_digest(source, "sha256").hexdigest()
    return {"file": path.name, "sha256": digest, "size_bytes": path.stat().st_size}


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--original", type=Path, nargs="+", required=True)
    parser.add_argument("--patched", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    preserve_full_configuration_identity()

    original = {}
    conflicts = []
    for source in args.original:
        for key, value in resource_entries(source).items():
            if key in original and original[key] != value:
                conflicts.append(key)
            original[key] = value
    patched = resource_entries(args.patched)
    missing = sorted(original.keys() - patched.keys())
    added = sorted(patched.keys() - original.keys())
    changed = [
        {"key": key, "before": original[key], "after": patched[key]}
        for key in sorted(original.keys() & patched.keys())
        if original[key] != patched[key]
    ]
    result = {
        "schema_version": 1,
        "original_inputs": [identity(path) for path in args.original],
        "patched_input": identity(args.patched),
        "original_configuration_count": len(original),
        "patched_configuration_count": len(patched),
        "source_conflicts": conflicts,
        "missing": [{"key": key, "entry": original[key]} for key in missing],
        "added": [{"key": key, "entry": patched[key]} for key in added],
        "changed": changed,
    }
    args.output.write_text(
        json.dumps(result, ensure_ascii=False, indent=2) + "\n", encoding="utf-8"
    )
    print(json.dumps({
        key: len(value) if isinstance(value, list) else value
        for key, value in result.items()
        if key not in {"original_inputs", "patched_input"}
    }))


if __name__ == "__main__":
    main()
