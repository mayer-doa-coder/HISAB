import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import test from "node:test";
import { assessLowStock } from "../src/domain/low-stock.ts";

const fixture = new URL(
  "../../research/fixtures/low-stock.csv",
  import.meta.url,
);
const [header, ...rows] = readFileSync(fixture, "utf8").trim().split(/\r?\n/);
assert.equal(header, "case,onHand,minimum,demandBeforeDelivery,expected");
assert.ok(rows.length > 0);

function quantity(value: string): bigint | null {
  return value === "" ? null : BigInt(value);
}

for (const row of rows) {
  const fields = row.split(",");
  assert.equal(fields.length, 5);
  const [name, onHand, minimum, demand, expected] = fields;
  test(name, () => {
    const actual = assessLowStock(
      quantity(onHand),
      quantity(minimum),
      quantity(demand),
    );
    assert.equal(actual, expected);
  });
}
