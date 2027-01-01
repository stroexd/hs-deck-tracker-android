#!/usr/bin/env python3
"""Copies the store listing for Google Play, which rejects screenshots taller than twice their width."""
import shutil
import sys
from pathlib import Path

from PIL import Image

target = Path(sys.argv[1])
shutil.copytree(Path(__file__).parent.parent / "fastlane/metadata/android", target)
for path in target.glob("*/images/phoneScreenshots/*.png"):
    shot = Image.open(path).convert("RGB")
    width = max(shot.width, (shot.height + 1) // 2)
    padded = Image.new("RGB", (width, shot.height), shot.getpixel((0, shot.height // 2)))
    padded.paste(shot, ((width - shot.width) // 2, 0))
    padded.save(path)
