package io.github.mayerdoacoder.hisab.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class FiguresTest {
    @Test
    fun formatsTakaInBothDigitScripts() {
        listOf(
            Triple(0L, "৳0", "৳০"),
            Triple(1L, "৳0.01", "৳০.০১"),
            Triple(10_000L, "৳100", "৳১০০"),
            Triple(99_999L, "৳999.99", "৳৯৯৯.৯৯"),
            Triple(100_000L, "৳1,000", "৳১,০০০"),
            Triple(10_000_000L, "৳1,00,000", "৳১,০০,০০০"),
            Triple(1_234_567_850L, "৳1,23,45,678.50", "৳১,২৩,৪৫,৬৭৮.৫০"),
            Triple(-4_000L, "-৳40", "-৳৪০"),
        ).forEach { (poisha, english, bangla) ->
            assertEquals(english, formatTaka(poisha, banglaDigits = false))
            assertEquals(bangla, formatTaka(poisha, banglaDigits = true))
        }
    }

    @Test
    fun groupsCounts() {
        assertEquals("0", formatCount(0, banglaDigits = false))
        assertEquals("১,২৩,৪৫৬", formatCount(123_456, banglaDigits = true))
    }
}
