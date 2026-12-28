"""01.06 rehearsal. Create every input locally, with no questions or real sales."""

import json
import random
import tempfile
import unittest
from datetime import date, timedelta
from pathlib import Path

from cryptography.fernet import Fernet, InvalidToken

from rehearse_research_privacy import ROOT, digest, dummy_batch, encode, quotas_met


def sample_ids(count):
    return random.Random(106).sample(range(count), (count + 4) // 5)


def comparison_key(text):
    digits = str.maketrans("০১২৩৪৫৬৭৮৯", "0123456789")
    return " ".join(text.lower().translate(digits).split())


def reviewed_counts(first, second):
    """Intent agreement on the doubly labelled subset, before discussion."""
    size = len(second)
    matches = sum(first[i] == label for i, label in second.items())
    expected_pairs = sum(
        first[i] == label for i in second for label in second.values()
    )
    denominator = size * size - expected_pairs
    kappa = (matches * size - expected_pairs) / denominator if denominator else None
    return matches, kappa


def open_for_scoring(payload, expected):
    if digest(payload) != expected:
        raise ValueError("Digest mismatch")
    return json.loads(payload)


def forecast_days(start, end):
    if (end - start).days + 1 < 56:
        return []
    return [end - timedelta(days=i) for i in reversed(range(28))]


def split_shop(sales, reserved_days):
    """One fictional source and shop, with a common calendar for its products."""
    eligible = sorted(
        (sale["day"], sale["id"]) for sale in sales
        if sale["status"] == "completed" and 1 <= len(set(sale["items"])) <= 30
    )
    count = (len(eligible) + 4) // 5
    cart = {sale_id for _, sale_id in eligible[len(eligible) - count:]}
    forecast = {sale["id"] for sale in sales if sale["day"] in reserved_days}
    allowed = [sale for sale in sales if sale["id"] not in cart | forecast]
    return forecast, cart, allowed


def reveal(items, ordered):
    products = list(dict.fromkeys(items))
    if len(products) < 2:
        return None
    if not ordered:
        products.sort()
        random.Random(106).shuffle(products)
    cut = len(products) // 2
    return products[:cut], products[cut:]


class DatasetRehearsal(unittest.TestCase):
    def setUp(self):
        base = Path(tempfile.gettempdir()).resolve()
        if base == ROOT or ROOT in base.parents:
            self.fail("Choose temporary storage outside the checkout")
        workspace = tempfile.TemporaryDirectory(prefix="hisab-0106-", dir=base)
        self.addCleanup(workspace.cleanup)
        self.folder = Path(workspace.name)
        self.keys = {}

    def save(self, name, data, *readers):
        # Model a separate encrypted file for each group of authorized readers.
        key = Fernet.generate_key()
        (self.folder / name).write_bytes(Fernet(key).encrypt(encode(data)))
        for role in readers:
            self.keys[role, name] = key

    def read(self, role, name):
        key = self.keys.get((role, name))
        if key is None:
            raise PermissionError("Role has no key for this file")
        return Fernet(key).decrypt((self.folder / name).read_bytes())

    def deny(self, name, *roles):
        self.assertTrue((self.folder / name).is_file())
        for role in roles:
            with self.subTest(role=role, file=name), self.assertRaises(PermissionError):
                self.read(role, name)

    def handoff(self, *, frozen, final_run):
        if not frozen or not final_run:
            raise PermissionError("Evaluation is closed")
        key = self.keys["R1", "sealed"]
        self.keys["runner", "sealed"] = key

    def test_writer_isolation_and_recount(self):
        combined = []
        for number in (1, 2, 3):
            writer = f"W{number}"
            name = f"batch-{number}"
            self.save(name, dummy_batch(number), writer, "R1")
            self.assertEqual(self.read(writer, name), self.read("R1", name))
            combined.extend(tuple(row) for row in json.loads(self.read("R1", name)))
            self.deny(name, "R2", "developer", "AI", "public",
                      *sorted({"W1", "W2", "W3"} - {writer}))
        self.assertTrue(quotas_met(combined))
        # Numeric metadata stands in for the submissions. Only marker IDs are compared.
        markers = [f"item {i}" for i in range(300)]
        markers[-1] = " ITEM   ০ "
        unique = {}
        for marker, row in zip(markers, combined):
            unique.setdefault(comparison_key(marker), row)
        self.assertEqual(len(unique), 299)
        self.assertFalse(quotas_met(list(unique.values())))
        development = {comparison_key("dev 1")}
        self.assertIn(comparison_key(" DEV   ১ "), development)
        unique["replacement"] = (3, 100, combined[-1][2], combined[-1][3])
        self.assertTrue(quotas_met(list(unique.values())))
        self.assertTrue(development.isdisjoint(unique))

    def test_blind_sample_and_decisions(self):
        for size, count in ((300, 60), (301, 61)):
            ids = sample_ids(size)
            self.assertEqual(len(set(ids)), count)
            self.assertEqual(ids, sample_ids(size))
        self.save("sample", ids, "R1", "R2")
        self.save("first", [i % 8 for i in range(size)], "R1")
        self.deny("first", "R2", "developer", "AI", "public")
        self.deny("sample", "developer", "AI", "W1", "public")
        with self.assertRaises(InvalidToken):
            Fernet(self.keys["R2", "sample"]).decrypt((self.folder / "first").read_bytes())
        assigned = json.loads(self.read("R2", "sample"))
        second = [[i, i % 8] for i in assigned]
        second[0][1] = (second[0][1] + 1) % 8
        self.save("second", second, "R2", "R1")
        first = json.loads(self.read("R1", "first"))
        labels = dict(json.loads(self.read("R1", "second")))
        matches, kappa = reviewed_counts(first, labels)
        self.assertEqual(matches, 60)
        self.assertTrue(0 < kappa < 1)
        self.assertIsNone(reviewed_counts([1, 1], {0: 1, 1: 1})[1])
        log = [[i, first[i], label, first[i], "fixture-rule"]
               for i, label in labels.items() if first[i] != label]
        self.save("decisions", log, "R1", "R2")
        self.assertEqual(len(json.loads(self.read("R2", "decisions"))), 1)
        self.deny("decisions", "developer", "AI", "public")

    def test_digest_only_until_final_run(self):
        self.save("sealed", dummy_batch(1) + dummy_batch(2) + dummy_batch(3), "R1")
        self.deny("sealed", "developer", "AI", "R2", "public", "runner")
        sealed = self.read("R1", "sealed")
        project = self.folder / "mock-project"
        project.mkdir()
        checksum = project / "v1.sha256"
        checksum.write_text(digest(sealed), encoding="ascii")
        self.assertEqual(list(project.iterdir()), [checksum])
        expected = checksum.read_text(encoding="ascii")
        self.assertRegex(expected, r"^[a-f0-9]{64}$")
        for frozen, final in ((False, False), (False, True), (True, False)):
            with self.assertRaises(PermissionError):
                self.handoff(frozen=frozen, final_run=final)
            self.deny("sealed", "runner")
        self.handoff(frozen=True, final_run=True)
        self.deny("sealed", "developer", "AI", "public")
        copy = self.read("runner", "sealed")
        with self.assertRaisesRegex(ValueError, "Digest mismatch"):
            open_for_scoring(copy + b" ", expected)
        rows = open_for_scoring(copy, expected)
        self.assertEqual(len(rows), 300)

    def test_forecast_calendar(self):
        start = date(2026, 1, 1)
        end = start + timedelta(days=55)
        self.assertEqual(forecast_days(start, end - timedelta(days=1)), [])
        days = forecast_days(start, end)
        self.assertEqual((days[0], days[-1]), (date(2026, 1, 29), date(2026, 2, 25)))
        self.assertEqual(len(days), 28)
        blocks = [days[i:i + 7] for i in range(0, len(days), 7)]
        self.assertEqual([len(block) for block in blocks], [7, 7, 7, 7])
        self.assertEqual([(b[0] - start).days + 1 for b in blocks], [29, 36, 43, 50])

    def test_overlap_and_sales_access(self):
        # Reuse IDs across shops and sources to expose accidental pooling.
        start = date(2026, 1, 1)
        days = {d.isoformat() for d in forecast_days(start, start + timedelta(days=55))}
        for source, shop, count in (("mock-synthetic", "a", 25), ("mock-synthetic", "b", 26),
                                    ("mock-public", "a", 26)):
            sales = []
            for i in range(1, count + 1):
                day = 20 if i == 21 else i  # Tie on the boundary between IDs 20 and 21.
                if i == count:
                    day = 56
                sales.append(dict(id=i, day=(start + timedelta(days=day - 1)).isoformat(),
                                  items=[1, 1, 2, 3] if i != 22 else [1], status="completed"))
            sales.extend([
                dict(id=90, day="2026-02-01", items=list(range(31)), status="completed"),
                dict(id=91, day="2026-02-01", items=[1], status="reversed"),
            ])
            name = f"{source}-{shop}"
            self.save(name, sales[::-1], "preparer")
            self.deny(name, "developer", "AI", "public")
            source_rows = json.loads(self.read("preparer", name))
            forecast, cart, allowed = split_shop(source_rows, days)
            self.assertEqual(cart, set(range(21, count + 1)))
            self.assertEqual(forecast, {90, 91, count})
            self.assertEqual(cart & forecast, {count})
            self.save(name + "-reserved", sorted(cart | forecast), "preparer", "runner")
            self.deny(name + "-reserved", "developer", "AI", "public")
            self.save(name + "-dev", allowed, "developer")
            exported = json.loads(self.read("developer", name + "-dev"))
            self.assertEqual({r["id"] for r in exported}, set(range(1, 21)))
            self.assertEqual(len(exported), 20)

    def test_cart_reveals(self):
        self.assertIsNone(reveal([1, 1], ordered=True))
        self.assertEqual(reveal([2, 2, 1, 3], ordered=True), ([2], [1, 3]))
        shuffled = reveal([2, 1, 3], ordered=False)
        self.assertEqual(shuffled, reveal([3, 1, 2], ordered=False))
        self.save("hidden", shuffled[1], "scorer")
        self.deny("hidden", "developer", "AI", "public", "frequency", "ordinary", "recency")
        self.save("visible", shuffled[0], "frequency", "ordinary", "recency")
        for ranker in ("frequency", "ordinary", "recency"):
            self.assertEqual(json.loads(self.read(ranker, "visible")), shuffled[0])


if __name__ == "__main__":
    unittest.main(verbosity=2)
