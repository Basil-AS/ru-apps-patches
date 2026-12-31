#!/usr/bin/env python3
"""Shared helpers for diagnostic and release scripts."""

from __future__ import annotations

import hashlib
import re
import subprocess
from pathlib import Path
from typing import Sequence

_SENSITIVE_PATTERNS = (
    re.compile(r"/home/[^\s\"']+"),
    re.compile(r"/Users/[^\s\"']+"),
    re.compile(r"[A-Za-z]:\\Users\\[^\s\"']+"),
    re.compile(r"gh[pousr]_[A-Za-z0-9_]{20,}"),
    re.compile(r"github_pat_[A-Za-z0-9_]{20,}"),
    re.compile(r"\b(?:\d{1,3}\.){3}\d{1,3}\b"),
    re.compile(r"(?i)\b(?:bearer|token|password|secret)\s*[:=]\s*[^\s\"']+"),
)


def sha256_file(path: Path) -> str:
    """Return lowercase SHA-256 hex digest computed incrementally."""
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def run_command(
    command: Sequence[str],
    *,
    cwd: Path | None = None,
    timeout: int = 120,
    check: bool = True,
) -> subprocess.CompletedProcess[str]:
    """Run a subprocess capturing UTF-8 text safely."""
    return subprocess.run(
        list(command),
        cwd=cwd,
        timeout=timeout,
        text=True,
        encoding="utf-8",
        errors="replace",
        capture_output=True,
        check=check,
    )


def sanitize_text(text: str, max_length: int = 2000) -> str:
    """Redact local paths, tokens, IPs and secret assignments from diagnostic text."""
    cleaned = text
    for pattern in _SENSITIVE_PATTERNS:
        cleaned = pattern.sub("<REDACTED>", cleaned)
    if len(cleaned) > max_length:
        cleaned = cleaned[:max_length] + "...<truncated>"
    return cleaned
