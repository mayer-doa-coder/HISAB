"""01.05 fictional rehearsal only. No input files, credentials or live deletion mode."""

import csv
import hashlib
import io
import json
import random
import re
import tempfile
import unittest
from datetime import date
from pathlib import Path

from cryptography.fernet import Fernet, InvalidToken


ROOT = Path(__file__).resolve().parents[1]
ETHICS = ROOT / "research" / "ethics"


def digest(data):
    return hashlib.sha256(data).hexdigest()


def encode(data):
    return json.dumps(data, sort_keys=True).encode()


def anniversary(released):
    if (released.month, released.day) == (2, 29):
        return date(released.year + 1, 2, 28)
    return released.replace(year=released.year + 1)


def can_use(decision, *, cleared=True, eligible=True, evidence=True):
    return cleared and eligible and evidence and decision == "yes"


def next_code(prefix, reserved):
    width = {"P": 2, "S": 2, "W": 1, "R": 1}[prefix]
    last = max((int(code[1:]) for code in reserved if code.startswith(prefix)), default=0)
    return f"{prefix}{last + 1:0{width}d}"


def public_items(offers, decisions, material, terms):
    """Dummy item -> required contributor codes. All contributors must opt in."""
    result = []
    for item, contributors in material.items():
        expected = ("yes", digest(item.encode()), digest(terms))
        if contributors and all(
            can_use(decisions.get(code)) and offers.get((code, item)) == expected
            for code in contributors
        ):
            result.append(item)
    return encode(result)


def dummy_batch(writer):
    # Integer placeholders only. No questions, labels or development examples.
    return [(writer, i, (i + writer) % 3, i % 8) for i in range(100)]


def quotas_met(rows):
    writers = {row[0] for row in rows}
    return (
        len(writers) == 3 and len(set(rows)) == len(rows) >= 300
        and all(sum(row[2] == lang for row in rows) >= 100 for lang in range(3))
        and all(sum(row[3] == intent for row in rows) >= 20 for intent in range(8))
        and all({r[2] for r in rows if r[0] == w} == {0, 1, 2} for w in writers)
    )


class Rehearsal(unittest.TestCase):
    def setUp(self):
        base = Path(tempfile.gettempdir()).resolve()
        if base == ROOT or ROOT in base.parents:
            self.fail("A temporary directory outside the checkout is required.")
        temp = tempfile.TemporaryDirectory(prefix="hisab-fiction-", dir=base)
        self.addCleanup(temp.cleanup)
        self.folder = Path(temp.name)

    def test_blank_registers_and_roles(self):
        for name, field in (("Identity", "private_contact_reference"),
                            ("Decisions", "evidence_ref"), ("Permissions", "terms_sha256"),
                            ("Retention", "effective_due")):
            with (ETHICS / "templates" / (name + ".csv")).open(encoding="utf-8") as file:
                header, = csv.reader(file)
            self.assertIn(field, header)
            self.assertEqual("participant_code" in header, name != "Retention")
        for lang, words in {"bn": ("১২ মাস", "প্রকাশ", "কোড", "না"),
                            "en": ("12 months", "public", "code", "No")}.items():
            form = (ETHICS / f"Participation.{lang}.md").read_text(encoding="utf-8")
            for text in ("P1", "v1.0.0", "SoftwareX", *words):
                self.assertIn(text, form)
            self.assertEqual(form.count("☐"), 7)
        permission = (ETHICS / "Publication.md").read_text(encoding="utf-8")
        for term in ("হ্যাঁ", "না।", "Yes.", "No.", "CC BY 4.0", "commercial", "ব্যবসার"):
            self.assertIn(term, permission)

    def test_research_choice(self):
        for value in (None, "pending", "no", "withdrawn", "yes/no"):
            self.assertFalse(can_use(value))
        for gate in ("cleared", "eligible", "evidence"):
            self.assertFalse(can_use("yes", **{gate: False}))
        self.assertTrue(can_use("yes"))

    def test_private_code_register(self):
        reserved = {"P01", "P03", "W1", "R1", "S01"}  # Includes retired codes.
        for prefix, expected in (("P", "P04"), ("P", "P05"), ("S", "S02"),
                                 ("W", "W2"), ("R", "R2")):
            code = next_code(prefix, reserved)
            self.assertEqual(code, expected)
            reserved.add(code)
        with (ETHICS / "templates" / "Decisions.csv").open(encoding="utf-8") as template:
            header, = csv.reader(template)
        register = io.StringIO()
        writer = csv.writer(register)
        writer.writerow(header)
        for day, decision in enumerate(("pending", "yes", "withdrawn"), 1):
            writer.writerow(["P04", "volunteer", "usability-v1", "P1", "bn", decision,
                             f"2028-01-0{day}", f"mock-{day}", "checker", "handler"])
        key = Fernet(Fernet.generate_key())
        path = self.folder / "register"
        path.write_bytes(key.encrypt(register.getvalue().encode()))
        rows = list(csv.DictReader(io.StringIO(key.decrypt(path.read_bytes()).decode())))
        self.assertEqual([can_use(row["decision"]) for row in rows], [False, True, False])
        self.assertNotIn("private_contact_reference", rows[-1])
        self.assertFalse(can_use(rows[-1]["decision"]))

    def test_separate_public_subset(self):
        decisions = {"W1": "yes", "R1": "yes"}
        items = {"dummy-a": ["W1", "R1"], "dummy-b": ["W1"]}
        terms = b"dummy-archive / CC BY 4.0 / group credit / v1"
        offers = {}
        for code in decisions:
            offers[code, "dummy-a"] = ("yes", digest(b"dummy-a"), digest(terms))
        for reply in (None, "no", "withdrawn", "yes"):
            if reply:
                offers["W1", "dummy-b"] = (reply, digest(b"dummy-b"), digest(terms))
            result = public_items(offers, decisions, items, terms)
            self.assertEqual(json.loads(result), list(items) if reply == "yes" else ["dummy-a"])
            self.assertTrue(can_use(decisions["W1"]))
        self.assertEqual(public_items(offers, decisions, items, terms + b" changed"), b"[]")
        self.assertEqual(public_items(offers, decisions, {"edited": ["W1"]}, terms), b"[]")
        decisions["R1"] = "withdrawn"
        subset = public_items(offers, decisions, items, terms)
        self.assertEqual(subset, b'["dummy-b"]')
        self.assertNotEqual(digest(subset), digest(result))
        stage = self.folder / "public"
        stage.mkdir()
        (stage / "items.json").write_bytes(subset)
        (stage / "items.sha256").write_text(digest(subset), encoding="ascii")
        self.assertEqual({p.name for p in stage.iterdir()}, {"items.json", "items.sha256"})
        self.assertEqual(digest((stage / "items.json").read_bytes()),
                         (stage / "items.sha256").read_text(encoding="ascii"))
        forbidden = re.compile(r"dummy-a|[WPR]\d|consent|lookup|restricted|individual|[0০][1১]\d{9}")
        for token in ("dummy-a", "P01", "consent", "lookup", "restricted", "individual",
                      "01000000000", "০১০০০০০০০০০"):
            self.assertRegex(token, forbidden)
        self.assertNotRegex(subset.decode(), forbidden)
        decisions["W1"] = "withdrawn"
        self.assertEqual(public_items(offers, decisions, items, terms), b"[]")

    def test_replacement_before_freeze_after_freeze_and_after_scoring(self):
        original = dummy_batch(1) + dummy_batch(2) + dummy_batch(3)
        self.assertTrue(quotas_met(original))
        for phase in ("working", "frozen", "scored"):
            with self.subTest(phase=phase):
                retired = {}
                pending = {"data": original}
                if phase != "working":
                    pending["version"] = "v1"
                    pending["digest"] = digest(encode(original))
                if phase == "scored":
                    pending["result"] = sum(r[0] for r in original)
                    self.assertEqual(pending["result"], 600)
                if "version" in pending:
                    retired[pending["version"]] = pending["digest"]
                pending.clear()
                remaining = [row for row in original if row[0] != 1]
                self.assertFalse(quotas_met(remaining))
                replacement = remaining + dummy_batch(4)
                self.assertTrue(quotas_met(replacement))
                self.assertTrue(all(row[0] != 1 for row in replacement))
                sample = random.Random(105).sample(replacement, (len(replacement) + 4) // 5)
                self.assertEqual(len(set(sample)), 60)
                pending["data"] = replacement
                if phase != "working":
                    pending["digest"] = digest(encode(replacement))
                    self.assertNotEqual(retired["v1"], pending["digest"])
                    pending["version"] = "v2"
                self.assertNotIn(pending.get("version"), retired)
                if phase == "scored":
                    pending["result"] = sum(r[0] for r in replacement)
                    self.assertEqual(pending["result"], 900)

    def test_encrypted_copies_and_deadlines(self):
        release = date(2028, 2, 29)
        deadline = anniversary(release)
        self.assertEqual(deadline, date(2029, 2, 28))
        self.assertEqual(anniversary(date(2027, 9, 15)), date(2028, 9, 15))
        business = self.folder / "shop-backup"
        business.write_bytes(b"fictional shop")
        keys = {area: Fernet(Fernet.generate_key()) for area in ("identity", "consent", "raw")}
        for area in keys:
            (self.folder / area).mkdir()
        for area in ("identity", "consent"):
            path = self.folder / area / "dummy"
            payload = encode(["P01", area])
            path.write_bytes(keys[area].encrypt(payload))
            self.assertEqual(keys[area].decrypt(path.read_bytes()), payload)
            with self.assertRaises(InvalidToken):
                keys["raw"].decrypt(path.read_bytes())

        # Synthetic authority, reason and review date for two exceptions.
        exceptions = {
            "short": ("mock-rule-1", "shorter period", date(2028, 5, 1), date(2028, 6, 1)),
            "held": ("mock-rule-2", "mandatory hold", deadline, date(2029, 4, 1)),
        }
        due = {"withdrawn": date(2028, 3, 1), "ordinary": deadline}
        for group, (authority, reason, review, end) in exceptions.items():
            self.assertTrue(authority and reason and review <= end)
            due[group] = end
        copies = {}
        raw = self.folder / "raw"
        for group in due:
            copies[group] = []
            for slot in ("working", "export", "backup"):
                path = raw / f"{group}-{slot}"
                data = encode(["dummy", group])
                path.write_bytes(keys["raw"].encrypt(data))
                self.assertEqual(keys["raw"].decrypt(path.read_bytes()), data)
                copies[group].append(path)
        for today, expected in (
            (release, 12), (date(2028, 3, 1), 9), (date(2028, 6, 1), 6),
            (date(2029, 2, 27), 6), (deadline, 3), (date(2029, 4, 1), 0),
        ):
            for group, paths in copies.items():
                for path in paths:
                    if due[group] <= today and path.exists():
                        path.unlink()
                    self.assertEqual(path.exists(), today < due[group])
            self.assertEqual(len(list(raw.iterdir())), expected)
            self.assertEqual(business.read_bytes(), b"fictional shop")
            self.assertTrue((self.folder / "consent" / "dummy").exists())


if __name__ == "__main__":
    unittest.main(verbosity=2)
