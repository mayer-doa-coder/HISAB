"""Verify HISAB package identities, SDK levels and preview isolation in all three APKs."""

import os
import re
import subprocess
from pathlib import Path
from zipfile import ZipFile


ROOT = Path(__file__).resolve().parents[1]
APK_DIR = ROOT / "android/app/build/outputs/apk"
APP_ID = "io.github.mayerdoacoder.hisab"
PREVIEW_ID = f"{APP_ID}.preview"


def check_isolation(aapt: Path, apk: Path, metadata: str, preview: bool) -> None:
    resources = subprocess.check_output([aapt, "dump", "resources", apk], encoding="utf-8")
    for name in ("preview_label", "sample_notice", "sample_shop_name", "sample_reset", "sample_confirm", "sample_pending"):
        if (f"string/{name}" in resources) != preview:
            raise SystemExit(f"{apk.name}: unexpected packaging of string/{name}")

    # The fixture package, both customer IDs and the mixed product belong only in preview.
    markers = (b"Lio/github/mayerdoacoder/hisab/preview/", b"rahim-north", b"rahim-south", b"ajke koto sell hoise", "চা Premium 100g".encode())
    with ZipFile(apk) as archive:
        dex = [archive.read(name) for name in archive.namelist() if name.endswith(".dex")]
    if not dex or any(any(marker in data for data in dex) != preview for marker in markers):
        raise SystemExit(f"{apk.name}: preview code or fixture isolation failed")

    if preview:
        requested = set(re.findall(r"^uses-permission[^:]*: name='([^']+)'", metadata, re.MULTILINE))
        unexpected = requested - {f"{PREVIEW_ID}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"}
        if unexpected:
            raise SystemExit(f"{apk.name}: unexpected permissions {sorted(unexpected)}")


def check_apk(aapt: Path, apk: Path, expected_id: str) -> None:
    if not apk.is_file():
        raise SystemExit(f"Build the APK first: {apk}")
    metadata = subprocess.check_output(
        [aapt, "dump", "badging", apk], encoding="utf-8"
    )
    preview = expected_id == PREVIEW_ID
    bangla = "হিসাব প্রিভিউ" if preview else "হিসাব"
    expected = {
        "package: name=": expected_id,
        "minSdkVersion:": "26",
        "targetSdkVersion:": "36",
        "application-label:": bangla,
        "application-label-bn:": bangla,
        "application-label-en:": "HISAB Preview" if preview else "HISAB",
        "launchable-activity: name=": f"{APP_ID}.MainActivity",
    }
    for field, value in expected.items():
        match = re.search(rf"^{re.escape(field)}'([^']*)'", metadata, re.MULTILINE)
        actual = match[1] if match else None
        if actual != value:
            raise SystemExit(f"{apk.name} {field} expected {value!r}, got {actual!r}")
    check_isolation(aapt, apk, metadata, preview)
    print(f"PASS {apk.name} ({expected_id}) identity and preview isolation")


if __name__ == "__main__":
    sdk = os.environ.get("ANDROID_HOME")
    if not sdk:
        raise SystemExit("Set ANDROID_HOME to the Android SDK directory.")
    tool = "aapt2.exe" if os.name == "nt" else "aapt2"
    aapt = Path(sdk) / "build-tools" / "36.0.0" / tool
    if not aapt.is_file():
        raise SystemExit(f"Install Android SDK Build-Tools 36.0.0. Missing {aapt}")
    check_apk(aapt, APK_DIR / "debug/app-debug.apk", f"{APP_ID}.debug")
    check_apk(aapt, APK_DIR / "preview/app-preview.apk", PREVIEW_ID)
    check_apk(aapt, APK_DIR / "release/app-release-unsigned.apk", APP_ID)
