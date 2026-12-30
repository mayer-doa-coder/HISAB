import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import test from "node:test";
import { Temporal } from "@js-temporal/polyfill";
import {
  linePoisha,
  ProductUnits,
  parsePoisha,
  ratio,
  reverseRecorded,
  sumPoisha,
  WarningThresholds,
} from "../src/domain/amounts.ts";
import { ShopCalendar } from "../src/domain/shop-calendar.ts";

function rows(file: string, header: string) {
  const path = new URL(`../../research/fixtures/${file}.csv`, import.meta.url);
  const [first, ...lines] = readFileSync(path, "utf8").trim().split(/\r?\n/);
  assert.equal(first, header);
  assert.ok(lines.length > 0);
  return lines.map((line) => line.split(","));
}

function evaluate(operation: string, args: string[]) {
  const factor = (i: number) => ratio(BigInt(args[i]), BigInt(args[i + 1]));
  switch (operation) {
    case "money":
    case "allocation":
      return parsePoisha(args[0], operation === "allocation");
    case "quantity": {
      const custom =
        args.length === 6 ? new Map([[args[2], factor(4)]]) : undefined;
      const product = new ProductUnits(args[0], Number(args[1]), custom);
      return product.quantity(args[3], args[2]).scaled;
    }
    case "line":
      return linePoisha(
        BigInt(args[0]),
        BigInt(args[1]),
        args.length === 4 ? factor(2) : undefined,
      );
    case "basket":
      return sumPoisha(
        args.slice(1).map((q) => linePoisha(BigInt(args[0]), BigInt(q))),
      );
    case "sum":
      return sumPoisha(args.map(BigInt));
    case "reverse":
      return reverseRecorded(BigInt(args[0]));
    case "warn": {
      const warnings =
        args.length === 4
          ? new WarningThresholds(BigInt(args[2]), BigInt(args[3]))
          : new WarningThresholds();
      return warnings.requiresConfirmation(BigInt(args[0]), BigInt(args[1]));
    }
    default:
      throw new Error("Unknown operation");
  }
}

for (const [name, op, inputs, expected] of rows(
  "arithmetic",
  "case,operation,inputs,expected",
)) {
  test(name, () => {
    const run = () => evaluate(op, inputs.split("|"));
    if (expected === "invalid") assert.throws(run, RangeError);
    else assert.equal(String(run()), expected);
  });
}

for (const [
  name,
  zone,
  start,
  time,
  due,
  unpaid,
  calendar,
  business,
  overdue,
] of rows(
  "business-days",
  "case,zone,start,instant,due,unpaid,calendar,business,overdue",
)) {
  test(name, () => {
    const shop = new ShopCalendar("a", zone, start || undefined);
    const at = Temporal.Instant.from(time);
    const event = shop.dateEvent(at);
    assert.equal(event.calendarDate, calendar);
    assert.equal(event.businessDate, business);
    assert.equal(
      String(shop.isOverdue(due || null, BigInt(unpaid), at)),
      overdue,
    );
  });
}

test("late sync uses original rules and flags conflicts", () => {
  const at = Temporal.Instant.from("2026-12-21T19:00:00Z");
  const receipt = at.add({ hours: 24 });
  const shop = new ShopCalendar("a", "Asia/Dhaka");
  assert.throws(() => shop.schedule(at, "2026-12-22", "04:00"), RangeError);
  const revised = shop.schedule(at, "2026-12-23", "04:00");
  const late = revised.dateEvent(at, receipt);
  assert.equal(late.businessDate, "2026-12-22");
  assert.equal(late.occurredAt, at);
  assert.equal(late.serverReceivedAt, receipt);
  assert.equal(late.needsClockReview, false);
  assert.equal(revised.dateEvent(receipt, at).needsClockReview, true);
  assert.equal(
    revised.dateEvent(at, receipt, "2026-12-21").needsClockReview,
    true,
  );
  assert.equal(revised.dateEvent(receipt).businessDate, "2026-12-22");
  assert.equal(
    revised.dateEvent(receipt.add({ hours: 3 })).businessDate,
    "2026-12-23",
  );
});

test("recorded amounts survive pack changes", () => {
  const carton = (n: bigint) =>
    new ProductUnits("packet", 0, new Map([["carton", ratio(n)]])).quantity(
      "1",
      "carton",
    );
  const original = carton(24n);
  assert.equal(carton(12n).scaled, 12000n);
  assert.equal(reverseRecorded(original.scaled), -24000n);
  assert.equal(sumPoisha([11313n, reverseRecorded(11313n)]), 0n);
});
