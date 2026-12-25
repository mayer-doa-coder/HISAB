package io.github.mayerdoacoder.hisab.domain

import kotlin.math.absoluteValue

private const val POISHA_PER_TAKA = 100

/** Formats integer poisha, such as ৳1,00,000 or ৳১০০.৫০. Shows poisha only when there are any. */
fun formatTaka(
    poisha: Long,
    banglaDigits: Boolean,
): String {
    require(poisha != Long.MIN_VALUE) { "Amount out of range" }
    val amount = poisha.absoluteValue
    val fraction = amount % POISHA_PER_TAKA
    val sign = if (poisha < 0) "-" else ""
    val decimals = if (fraction == 0L) "" else "." + fraction.toString().padStart(2, '0')
    return "$sign৳${groupLakh(amount / POISHA_PER_TAKA)}$decimals".withDigits(banglaDigits)
}

fun formatCount(
    count: Int,
    banglaDigits: Boolean,
): String {
    require(count >= 0) { "Negative count" }
    return groupLakh(count.toLong()).withDigits(banglaDigits)
}

/** Groups the last three digits, then pairs, as in 1,23,45,678. */
private fun groupLakh(value: Long): String {
    val digits = value.toString()
    if (digits.length <= 3) return digits
    val pairs =
        digits
            .dropLast(3)
            .reversed()
            .chunked(2)
            .joinToString(",")
            .reversed()
    return "$pairs,${digits.takeLast(3)}"
}

private fun String.withDigits(bangla: Boolean): String {
    if (!bangla) return this
    return map { if (it in '0'..'9') '০' + (it - '0') else it }.joinToString("")
}
