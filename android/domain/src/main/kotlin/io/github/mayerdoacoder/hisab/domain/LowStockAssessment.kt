package io.github.mayerdoacoder.hisab.domain

enum class LowStockAssessment {
    UNCOUNTED,
    UNAVAILABLE,
    NO_ALERT,
    MANUAL,
    FORECAST,
    BOTH,
}

/**
 * Quantities use thousandths of the same base unit. Supply demand only when
 * both a usable forecast and a lead time exist. See §8.3 and D-E5.
 */
fun assessLowStock(
    onHand: Long?,
    minimum: Long?,
    demandBeforeDelivery: Long?,
): LowStockAssessment {
    if (onHand == null) return LowStockAssessment.UNCOUNTED
    if (minimum == null && demandBeforeDelivery == null) return LowStockAssessment.UNAVAILABLE

    val manual = minimum != null && onHand <= minimum
    val forecast = demandBeforeDelivery != null && onHand < demandBeforeDelivery
    return when {
        manual && forecast -> LowStockAssessment.BOTH
        manual -> LowStockAssessment.MANUAL
        forecast -> LowStockAssessment.FORECAST
        else -> LowStockAssessment.NO_ALERT
    }
}
