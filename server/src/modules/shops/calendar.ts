import type { Temporal } from "@js-temporal/polyfill";
import type { Pool, PoolClient } from "pg";
import { ShopCalendar } from "../../domain/shop-calendar.ts";

export async function createCalendar(
  db: Pool | PoolClient,
  shopId: string,
  zone: string,
  start = "00:00",
) {
  const calendar = new ShopCalendar(shopId, zone, start);
  await db.query(
    "INSERT INTO hisab.shop_settings (shop_id, timezone, business_day_start) VALUES ($1,$2,$3)",
    [shopId, zone, start],
  );
  return calendar;
}

export async function loadCalendar(db: Pool | PoolClient, shopId: string) {
  // Format local dates inside PostgreSQL so the driver's process timezone has no effect.
  const { rows } = await db.query(
    `SELECT s.timezone, to_char(s.business_day_start, 'HH24:MI') AS initial,
            to_char(c.effective_date, 'YYYY-MM-DD') AS day,
            to_char(c.business_day_start, 'HH24:MI') AS start
       FROM hisab.shop_settings s LEFT JOIN hisab.shop_day_changes c USING (shop_id)
      WHERE s.shop_id = $1 ORDER BY c.effective_date`,
    [shopId],
  );
  if (!rows.length) throw new RangeError("Unknown shop calendar");
  const changes = new Map<string, string>();
  for (const row of rows) if (row.day) changes.set(row.day, row.start);
  return new ShopCalendar(shopId, rows[0].timezone, rows[0].initial, changes);
}

// Run inside the caller's transaction, with its authorized shop ID and trusted clock.
export async function scheduleStart(
  client: PoolClient,
  shopId: string,
  now: Temporal.Instant,
  day: string,
  start: string,
) {
  await client.query(
    "SELECT shop_id FROM hisab.shop_settings WHERE shop_id = $1 FOR UPDATE",
    [shopId],
  );
  const calendar = await loadCalendar(client, shopId);
  const revised = calendar.schedule(now, day, start);
  await client.query(
    "INSERT INTO hisab.shop_day_changes (shop_id,effective_date,business_day_start) VALUES ($1,$2,$3)",
    [shopId, day, start],
  );
  return revised;
}
