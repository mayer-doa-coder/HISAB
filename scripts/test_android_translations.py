"""PV04 regression checks. Edit disposable copies of the Android resources only."""

import shutil
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path
from xml.etree import ElementTree as ET

from check_android_translations import SOURCE


class TranslationTest(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        root = Path(temp.name)
        self.source = root / "android/app/src"
        for xml in SOURCE.glob("*/res/values*/*.xml"):
            target = self.source / xml.relative_to(SOURCE)
            target.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(xml, target)
        self.script = root / "scripts/check_android_translations.py"
        self.script.parent.mkdir()
        shutil.copyfile(Path(__file__).with_name(self.script.name), self.script)

    def run_check(self):
        return subprocess.run(
            [sys.executable, self.script], capture_output=True, text=True, check=False
        )

    def test_missing_translation_in_each_language(self):
        for locale in ("bn", "en"):
            with self.subTest(locale=locale):
                folder = f"main/res/values-{locale}"
                path = self.source / folder / "strings.xml"
                original = path.read_bytes()
                root = ET.fromstring(original)
                root.remove(root.find("string[@name='app_name']"))
                ET.ElementTree(root).write(path, encoding="utf-8")
                result = self.run_check()
                self.assertNotEqual(result.returncode, 0)
                self.assertIn(f"{folder}: missing string/app_name", result.stderr)
                print(f"Expected failure: {result.stderr.strip()}")
                path.write_bytes(original)
                restored = self.run_check()
                self.assertEqual(restored.returncode, 0, restored.stderr)

    def test_another_file_and_source_set_cannot_hide_a_missing_key(self):
        folder = self.source / "pv04/res/values-en"
        folder.mkdir(parents=True)
        (folder / "labels.xml").write_text(
            '<resources><string name="app_name">Example</string></resources>',
            encoding="utf-8",
        )
        result = self.run_check()
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("pv04/res/values-bn: missing string/app_name", result.stderr)

    def test_empty_translation(self):
        path = self.source / "main/res/values-en/strings.xml"
        tree = ET.parse(path)
        tree.find("string[@name='app_name']").text = "  "
        tree.write(path, encoding="utf-8")
        result = self.run_check()
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("empty string/app_name", result.stderr)


if __name__ == "__main__":
    unittest.main()
