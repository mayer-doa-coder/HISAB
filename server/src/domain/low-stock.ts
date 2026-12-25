export type LowStockAssessment =
  "UNCOUNTED" | "UNAVAILABLE" | "NO_ALERT" | "MANUAL" | "FORECAST" | "BOTH";

// Compare thousandths of one base unit. Missing forecast or lead time means null demand.
export function assessLowStock(
  onHand: bigint | null,
  minimum: bigint | null,
  demandBeforeDelivery: bigint | null,
): LowStockAssessment {
  if (onHand === null) return "UNCOUNTED";
  if (minimum === null && demandBeforeDelivery === null) return "UNAVAILABLE";

  const manual = minimum !== null && onHand <= minimum;
  const forecast =
    demandBeforeDelivery !== null && onHand < demandBeforeDelivery;
  if (manual && forecast) return "BOTH";
  if (manual) return "MANUAL";
  if (forecast) return "FORECAST";
  return "NO_ALERT";
}
