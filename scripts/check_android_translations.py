"""Require explicit Bangla and English text in each Android app source set."""

from pathlib import Path
from xml.etree import ElementTree as ET


SOURCE = Path(__file__).resolve().parents[1] / "android/app/src"
REQUIRED = ("values", "values-bn", "values-en")


def check(source: Path = SOURCE) -> int:
    errors = []
    total = 0
    for res in sorted(source.glob("*/res")):
        keys = set()
        translations = {folder: set() for folder in REQUIRED}
        for path in sorted(res.glob("values*/*.xml")):
            location = path.relative_to(source)
            try:
                resources = ET.parse(path).getroot()
            except ET.ParseError as exc:
                errors.append(f"{location}: {exc}")
                continue

            for entry in resources:
                kind = entry.get("type") if entry.tag == "item" else entry.tag
                if kind not in ("string", "plurals", "string-array"):
                    continue
                name = entry.get("name")
                if not name:
                    errors.append(f"{location}: unnamed {kind}")
                    continue
                key = f"{kind}/{name}"
                keys.add(key)
                items = [entry] if kind == "string" else entry.findall("item")
                if not items or any(not "".join(item.itertext()).strip() for item in items):
                    errors.append(f"{location}: empty {key}")

                # A region, screen size or night override cannot fill a base locale.
                folder = path.parent.name
                if folder in translations:
                    if key in translations[folder]:
                        errors.append(f"{location}: duplicate {key}")
                    translations[folder].add(key)

        for folder, present in translations.items():
            for key in sorted(keys - present):
                errors.append(f"{res.parent.name}/res/{folder}: missing {key}")
        if keys:
            total += len(keys)
            print(f"{res.parent.name}: {len(keys)} text resources")
        elif res.parent.name == "main":
            errors.append("main/res: no text resources found")

    if not (source / "main/res").is_dir():
        errors.append("main/res: resource directory missing")
    if errors:
        raise SystemExit("\n".join(errors))
    print(f"PASS {total} text resources in default, Bangla and English")
    return total


if __name__ == "__main__":
    check()
