const maxStored = (1n << 63n) - 1n;

export function stored(value: bigint): bigint {
  if (typeof value !== "bigint" || value < -maxStored - 1n || value > maxStored)
    throw new RangeError("Integer outside signed 64-bit storage");
  return value;
}

function positive(value: bigint): bigint {
  if (stored(value) <= 0n) throw new RangeError("Expected a positive value");
  return value;
}

function digits(text: string): string {
  if (typeof text !== "string" || !/^[0-9০-৯]+([.][0-9০-৯]+)?$/.test(text))
    throw new RangeError("Expected unsigned decimal digits");
  return text.replace(/[০-৯]/g, (c) => String(c.charCodeAt(0) - 0x09e6));
}

// BDT input. Zero is allowed for an allocation, never for a manual ledger entry.
export function parsePoisha(text: string, allowZero = false): bigint {
  const [whole, fraction = ""] = digits(text).split(".");
  if (fraction.length > 2) throw new RangeError("Sub-poisha input");
  const poisha = BigInt(whole + fraction.padEnd(2, "0"));
  return allowZero ? stored(poisha) : positive(poisha);
}

export type UnitRatio = Readonly<{ numerator: bigint; denominator: bigint }>;

export function ratio(numerator: bigint, denominator = 1n): UnitRatio {
  return { numerator: positive(numerator), denominator: positive(denominator) };
}

const standard = new Map([
  ["kg", new Map([["g", ratio(1n, 1000n)]])],
  ["g", new Map([["kg", ratio(1000n)]])],
  ["l", new Map([["ml", ratio(1n, 1000n)]])],
  ["ml", new Map([["l", ratio(1000n)]])],
  ["piece", new Map([["dozen", ratio(12n)]])],
  ["dozen", new Map([["piece", ratio(1n, 12n)]])],
]);

export class ProductUnits {
  readonly baseUnit: string;
  readonly precision: number;
  private readonly conversions = new Map<string, UnitRatio>();

  constructor(
    baseUnit: string,
    precision: number,
    custom: ReadonlyMap<string, UnitRatio> = new Map(),
  ) {
    if (
      !baseUnit.trim() ||
      !Number.isInteger(precision) ||
      precision < 0 ||
      precision > 3
    )
      throw new RangeError("Invalid base unit or precision");
    this.baseUnit = baseUnit;
    this.precision = precision;
    for (const [unit, factor] of custom) {
      if (
        !unit.trim() ||
        unit === baseUnit ||
        standard.get(baseUnit)?.has(unit)
      )
        throw new RangeError("Invalid custom conversion");
      this.conversions.set(unit, ratio(factor.numerator, factor.denominator));
    }
  }

  ratio(unit: string): UnitRatio {
    if (unit === this.baseUnit) return ratio(1n);
    const factor =
      standard.get(this.baseUnit)?.get(unit) ?? this.conversions.get(unit);
    if (!factor) throw new RangeError("Missing unit conversion");
    return factor;
  }

  quantity(entered: string, unit = this.baseUnit) {
    const factor = this.ratio(unit);
    const [whole, fraction = ""] = digits(entered).split(".");
    const numerator = BigInt(whole + fraction) * factor.numerator * 1000n;
    const divisor = 10n ** BigInt(fraction.length) * factor.denominator;
    const scaled = numerator / divisor;
    const increment = 10n ** BigInt(3 - this.precision);
    if (scaled <= 0n || numerator % divisor !== 0n || scaled % increment !== 0n)
      throw new RangeError(
        `Expected positive multiples of ${increment} thousandths of ${this.baseUnit}`,
      );
    return {
      entered,
      unit,
      baseUnit: this.baseUnit,
      ratio: factor,
      scaled: stored(scaled),
    };
  }
}

// Keep the price-unit ratio exact until this line's single rounding step.
export function linePoisha(
  unitPrice: bigint,
  scaled: bigint,
  priceUnit = ratio(1n),
): bigint {
  if (stored(unitPrice) < 0n) throw new RangeError("Negative price");
  const product = unitPrice * stored(scaled) * positive(priceUnit.denominator);
  const divisor = 1000n * positive(priceUnit.numerator);
  const magnitude = product < 0n ? -product : product;
  const rounded = (magnitude + divisor / 2n) / divisor;
  return stored(product < 0n ? -rounded : rounded);
}

export function sumPoisha(lines: Iterable<bigint>): bigint {
  let total = 0n;
  for (const line of lines) total = stored(total + stored(line));
  return total;
}

export function reverseRecorded(value: bigint): bigint {
  return stored(-stored(value));
}

export class WarningThresholds {
  readonly amountPoisha: bigint;
  readonly quantityScaled: bigint;

  constructor(amountPoisha = 10_000_000n, quantityScaled = 1_000_000n) {
    this.amountPoisha = positive(amountPoisha);
    this.quantityScaled = positive(quantityScaled);
  }

  requiresConfirmation(poisha: bigint, scaled: bigint): boolean {
    if (stored(poisha) < 0n || stored(scaled) < 0n)
      throw new RangeError("Invalid entry");
    return poisha >= this.amountPoisha || scaled >= this.quantityScaled;
  }
}
