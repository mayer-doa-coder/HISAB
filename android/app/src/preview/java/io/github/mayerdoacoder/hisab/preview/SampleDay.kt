package io.github.mayerdoacoder.hisab.preview

import io.github.mayerdoacoder.hisab.domain.linePoisha
import io.github.mayerdoacoder.hisab.domain.parsePoisha
import io.github.mayerdoacoder.hisab.domain.sumPoisha
import java.io.Serializable

internal const val SAMPLE_PRODUCT = "চা Premium 100g"
internal const val PRICE_POISHA = 10_000L
internal const val START_PACKETS = 6
internal const val MINIMUM_PACKETS = 5

internal enum class Customer(
    val id: String,
    val label: String,
) {
    NORTH("rahim-north", "Rahim · North"),
    SOUTH("rahim-south", "Rahim · South"),
}

internal enum class Step { EDIT, CUSTOMER, REVIEW, FAILED, RECEIPT }

internal data class SampleSale(
    val packets: Int,
    val cash: Long,
    val baki: Long,
    val customer: Customer?,
) : Serializable {
    val total get() = packetTotal(packets)
}

private fun packetTotal(packets: Int) = linePoisha(PRICE_POISHA, packets * 1000L)

// At most six packets can be sold in this walkthrough. Bound pasted input before arithmetic.
private val amount = Regex("[0-9০-৯]{1,9}(\\.[0-9০-৯]{1,2})?")
private val whole = Regex("[0-9০-৯]{1,9}")

private fun allocation(raw: String): Long? {
    if (!amount.matches(raw)) return null
    return parsePoisha(raw, allowZero = true)
}

internal data class Draft(
    val quantity: String = "",
    val cashText: String = "",
    val bakiText: String? = null,
    val customer: Customer? = null,
) : Serializable {
    val packets get() = quantity.takeIf(whole::matches)?.toInt()?.takeIf { it > 0 }
    val total get() = packets?.let(::packetTotal)
    val cash get() = allocation(cashText)
    val baki get() = if (bakiText == null) 0L else allocation(bakiText)
    val difference: Long? get() {
        return total?.minus(cash ?: return null)?.minus(baki ?: return null)
    }

    fun validated(available: Int): SampleSale? {
        val count = packets ?: return null
        if (count > available || difference != 0L) return null
        if (bakiText != null && (customer == null || baki == 0L)) return null
        return SampleSale(count, requireNotNull(cash), requireNotNull(baki), customer.takeIf { bakiText != null })
    }
}

/** One bounded, fictional day. Only a review can append a sale, including on repeated taps. */
internal data class SampleDay(
    val sales: List<SampleSale> = emptyList(),
    val draft: Draft? = null,
    val step: Step = Step.EDIT,
    val lowExample: Boolean = false,
    val syncError: Boolean = false,
) : Serializable {
    val remaining get() = START_PACKETS - sales.sumOf { it.packets }
    val total get() = sumPoisha(sales.map { it.total })
    val cash get() = sales.sumOf { it.cash }
    val baki get() = sales.sumOf { it.baki }

    fun balance(customer: Customer) = sales.filter { it.customer == customer }.sumOf { it.baki }

    fun confirm(fail: Boolean): SampleDay {
        if (step != Step.REVIEW) return this
        val sale = draft?.validated(remaining) ?: return this
        if (fail) return copy(step = Step.FAILED)
        return copy(sales = sales + sale, draft = null, step = Step.RECEIPT, lowExample = false)
    }

    fun back() =
        when (step) {
            Step.REVIEW, Step.CUSTOMER -> copy(step = Step.EDIT)
            Step.FAILED -> copy(step = Step.REVIEW)
            Step.EDIT, Step.RECEIPT -> closeSale()
        }

    fun closeSale() = copy(draft = null, step = Step.EDIT)
}
