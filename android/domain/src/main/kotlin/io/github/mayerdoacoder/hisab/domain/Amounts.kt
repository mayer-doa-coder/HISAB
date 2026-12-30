package io.github.mayerdoacoder.hisab.domain

import java.math.BigInteger

private val decimal = Regex("[0-9০-৯]+([.][0-9০-৯]+)?")
private val thousand = BigInteger.valueOf(1000)

private fun BigInteger.checkedLong(): Long {
    require(bitLength() <= 63) { "Integer outside signed 64-bit storage" }
    return toLong()
}

private fun digits(text: String): String {
    require(decimal.matches(text)) { "Expected unsigned decimal digits" }
    return text.map { if (it in '০'..'৯') '0' + (it - '০') else it }.joinToString("")
}

/** BDT input. Zero is allowed for an allocation, never for a manual ledger entry. */
fun parsePoisha(
    text: String,
    allowZero: Boolean = false,
): Long {
    val value = digits(text)
    val fraction = value.substringAfter('.', "")
    require(fraction.length <= 2)
    val poisha = (value.substringBefore('.') + fraction.padEnd(2, '0')).toLong()
    require(allowZero || poisha > 0)
    return poisha
}

/** Base units per entered unit, scoped to a single product. */
data class UnitRatio(
    val numerator: Long,
    val denominator: Long = 1,
) {
    init {
        require(numerator > 0 && denominator > 0)
    }
}

private val standard =
    mapOf(
        "kg" to mapOf("g" to UnitRatio(1, 1000)),
        "g" to mapOf("kg" to UnitRatio(1000)),
        "l" to mapOf("ml" to UnitRatio(1, 1000)),
        "ml" to mapOf("l" to UnitRatio(1000)),
        "piece" to mapOf("dozen" to UnitRatio(12)),
        "dozen" to mapOf("piece" to UnitRatio(1, 12)),
    )

data class RecordedQuantity(
    val entered: String,
    val unit: String,
    val baseUnit: String,
    val ratio: UnitRatio,
    val scaled: Long,
)

class ProductUnits(
    val baseUnit: String,
    val precision: Int,
    conversions: Map<String, UnitRatio> = emptyMap(),
) {
    private val custom = conversions.toMap()

    init {
        require(baseUnit.isNotBlank() && precision in 0..3)
        require(custom.keys.none { it.isBlank() || it == baseUnit || it in standard[baseUnit].orEmpty() })
    }

    fun ratio(unit: String): UnitRatio {
        if (unit == baseUnit) return UnitRatio(1)
        return standard[baseUnit]?.get(unit) ?: requireNotNull(custom[unit]) { "Missing unit conversion" }
    }

    /** Convert before checking precision. A fractional pack may be an exact base quantity. */
    fun quantity(
        entered: String,
        unit: String = baseUnit,
    ): RecordedQuantity {
        val factor = ratio(unit)
        val value = digits(entered)
        val scale = BigInteger.TEN.pow(value.substringAfter('.', "").length)
        val numerator = value.replace(".", "").toBigInteger() * factor.numerator.toBigInteger() * thousand
        val divisor = scale * factor.denominator.toBigInteger()
        val (scaled, remainder) = numerator.divideAndRemainder(divisor)
        val increment = BigInteger.TEN.pow(3 - precision)
        require(scaled.signum() > 0 && remainder.signum() == 0 && scaled % increment == BigInteger.ZERO) {
            "Expected positive multiples of $increment thousandths of $baseUnit"
        }
        return RecordedQuantity(entered, unit, baseUnit, factor, scaled.checkedLong())
    }
}

/** Quantity is signed base thousandths. Retain the exact price-unit conversion until rounding. */
fun linePoisha(
    unitPrice: Long,
    scaled: Long,
    priceUnit: UnitRatio = UnitRatio(1),
): Long {
    require(unitPrice >= 0)
    val product = unitPrice.toBigInteger() * scaled.toBigInteger() * priceUnit.denominator.toBigInteger()
    val divisor = thousand * priceUnit.numerator.toBigInteger()
    val rounded = (product.abs() + divisor.shiftRight(1)) / divisor
    return (if (product.signum() < 0) -rounded else rounded).checkedLong()
}

fun sumPoisha(lines: Iterable<Long>): Long = lines.fold(0L, Math::addExact)

fun reverseRecorded(value: Long): Long = Math.negateExact(value)

data class WarningThresholds(
    val amountPoisha: Long = 10_000_000,
    val quantityScaled: Long = 1_000_000,
) {
    init {
        require(amountPoisha > 0 && quantityScaled > 0)
    }

    fun requiresConfirmation(
        poisha: Long,
        scaled: Long,
    ): Boolean {
        require(poisha >= 0 && scaled >= 0)
        return poisha >= amountPoisha || scaled >= quantityScaled
    }
}
