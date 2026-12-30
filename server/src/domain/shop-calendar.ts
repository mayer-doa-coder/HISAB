import { Temporal } from "@js-temporal/polyfill";
import { stored } from "./amounts.ts";

function localTime(value: string): Temporal.PlainTime {
  if (!/^([01]\d|2[0-3]):[0-5]\d$/.test(value))
    throw new RangeError("Expected HH:mm");
  return Temporal.PlainTime.from(value);
}

function calendarDate(value: string): Temporal.PlainDate {
  if (!/^\d{4}-\d\d-\d\d$/.test(value))
    throw new RangeError("Expected YYYY-MM-DD");
  return Temporal.PlainDate.from(value, { overflow: "reject" });
}

// Each change names the first business date using the new start.
export class ShopCalendar {
  readonly shopId: string;
  readonly zone: string;
  readonly initialStart: string;
  private readonly history: readonly [string, string][];

  constructor(
    shopId: string,
    zone: string,
    initialStart = "00:00",
    changes: ReadonlyMap<string, string> = new Map(),
  ) {
    if (!shopId.trim()) throw new RangeError("Missing shop");
    Temporal.Instant.fromEpochMilliseconds(0).toZonedDateTimeISO(zone);
    localTime(initialStart);
    this.shopId = shopId;
    this.zone = zone;
    this.initialStart = initialStart;
    this.history = Array.from(changes).sort(([a], [b]) => a.localeCompare(b));
    for (const [date, start] of this.history) {
      calendarDate(date);
      localTime(start);
    }
  }

  schedule(
    today: Temporal.Instant,
    effectiveDate: string,
    start: string,
  ): ShopCalendar {
    const localDate = today.toZonedDateTimeISO(this.zone).toPlainDate();
    if (
      Temporal.PlainDate.compare(calendarDate(effectiveDate), localDate) <= 0 ||
      effectiveDate <= (this.history.at(-1)?.[0] ?? "")
    )
      throw new RangeError("Expected a new future business date");
    return new ShopCalendar(
      this.shopId,
      this.zone,
      this.initialStart,
      new Map(this.history).set(effectiveDate, start),
    );
  }

  private startFor(date: Temporal.PlainDate): string {
    const day = date.toString();
    return (
      this.history.findLast(([effective]) => effective <= day)?.[1] ??
      this.initialStart
    );
  }

  dateEvent(
    occurredAt: Temporal.Instant,
    serverReceivedAt: Temporal.Instant | null = null,
    reportedDate: string | null = null,
  ) {
    const localDate = occurredAt.toZonedDateTimeISO(this.zone).toPlainDate();
    const boundary = localDate
      .toZonedDateTime({
        timeZone: this.zone,
        plainTime: localTime(this.startFor(localDate)),
      })
      .toInstant();
    const day =
      Temporal.Instant.compare(occurredAt, boundary) < 0
        ? localDate.subtract({ days: 1 })
        : localDate;
    return {
      shopId: this.shopId,
      occurredAt,
      serverReceivedAt,
      calendarDate: localDate.toString(),
      businessDate: day.toString(),
      businessDayStart: this.startFor(day),
      needsClockReview:
        (serverReceivedAt !== null &&
          Temporal.Instant.compare(occurredAt, serverReceivedAt) > 0) ||
        (reportedDate !== null && reportedDate !== day.toString()),
    };
  }

  isOverdue(
    dueDate: string | null,
    unpaidPoisha: bigint,
    now: Temporal.Instant,
  ): boolean {
    if (stored(unpaidPoisha) < 0n) throw new RangeError("Invalid balance");
    return (
      dueDate !== null &&
      unpaidPoisha > 0n &&
      Temporal.PlainDate.compare(
        now.toZonedDateTimeISO(this.zone).toPlainDate(),
        calendarDate(dueDate),
      ) > 0
    );
  }
}
