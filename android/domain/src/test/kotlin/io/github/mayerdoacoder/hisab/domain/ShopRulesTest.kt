package io.github.mayerdoacoder.hisab.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

class ShopRulesTest {
    private fun rows(
        file: String,
        header: String,
    ): List<List<String>> {
        val stream = requireNotNull(javaClass.getResourceAsStream("/$file.csv"))
        val lines = stream.bufferedReader().use { it.readLines() }
        assertEquals(header, lines.first())
        assertTrue(lines.size > 1)
        return lines.drop(1).map { it.split(',') }
    }

    private fun evaluate(
        operation: String,
        args: List<String>,
    ): Any {
        fun number(i: Int) = args[i].toLong()

        fun ratio(i: Int) = UnitRatio(number(i), number(i + 1))

        return when (operation) {
            "money", "allocation" -> parsePoisha(args.single(), allowZero = operation == "allocation")
            "quantity" -> {
                val conversions = if (args.size == 6) mapOf(args[2] to ratio(4)) else emptyMap()
                val product = ProductUnits(args[0], args[1].toInt(), conversions)
                product.quantity(args[3], args[2]).scaled
            }
            "line" -> linePoisha(number(0), number(1), if (args.size == 4) ratio(2) else UnitRatio(1))
            "basket" -> sumPoisha(args.drop(1).map { linePoisha(number(0), it.toLong()) })
            "sum" -> sumPoisha(args.map(String::toLong))
            "reverse" -> reverseRecorded(number(0))
            "warn" -> {
                val thresholds = if (args.size == 4) WarningThresholds(number(2), number(3)) else WarningThresholds()
                thresholds.requiresConfirmation(number(0), number(1))
            }
            else -> error("Unknown operation $operation")
        }
    }

    @Test
    fun sharedArithmetic() {
        for ((name, operation, inputs, expected) in rows("arithmetic", "case,operation,inputs,expected")) {
            val actual =
                try {
                    evaluate(operation, inputs.split('|')).toString()
                } catch (_: IllegalArgumentException) {
                    "invalid"
                } catch (_: ArithmeticException) {
                    "invalid"
                }
            assertEquals(name, expected, actual)
        }
    }

    @Test
    fun sharedBusinessDates() {
        val header = "case,zone,start,instant,due,unpaid,calendar,business,overdue"
        for (row in rows("business-days", header)) {
            val zone = ZoneId.of(row[1])
            val shop = if (row[2].isEmpty()) ShopCalendar("a", zone) else ShopCalendar("a", zone, LocalTime.parse(row[2]))
            val at = Instant.parse(row[3])
            val event = shop.dateEvent(at)
            assertEquals(row[0], row[6], event.calendarDate.toString())
            assertEquals(row[0], row[7], event.businessDate.toString())
            val due = row[4].takeIf { it.isNotEmpty() }?.let(LocalDate::parse)
            assertEquals(row[0], row[8], shop.isOverdue(due, row[5].toLong(), at).toString())
        }
    }

    @Test
    fun lateSyncUsesOriginalRulesAndFlagsConflicts() {
        val at = Instant.parse("2026-12-21T19:00:00Z")
        val receipt = at.plusSeconds(86400)
        val shop = ShopCalendar("a", ZoneId.of("Asia/Dhaka"))
        val day = LocalDate.parse("2026-12-22")
        val cutoff = LocalTime.of(4, 0)
        assertThrows(IllegalArgumentException::class.java) { shop.schedule(at, day, cutoff) }
        val revised = shop.schedule(at, day.plusDays(1), cutoff)
        val late = revised.dateEvent(at, receipt)
        assertEquals(day, late.businessDate)
        assertEquals(at, late.occurredAt)
        assertEquals(receipt, late.serverReceivedAt)
        assertFalse(late.needsClockReview)
        assertTrue(revised.dateEvent(receipt, at).needsClockReview)
        assertTrue(revised.dateEvent(at, receipt, day.minusDays(1)).needsClockReview)
        assertEquals(day, revised.dateEvent(receipt).businessDate)
        assertEquals(day.plusDays(1), revised.dateEvent(receipt.plusSeconds(10800)).businessDate)
    }

    @Test
    fun recordedAmountsSurvivePackChanges() {
        val original = ProductUnits("packet", 0, mapOf("carton" to UnitRatio(24))).quantity("1", "carton")
        val replacement = ProductUnits("packet", 0, mapOf("carton" to UnitRatio(12))).quantity("1", "carton")
        assertEquals(12000L, replacement.scaled)
        assertEquals(-24000L, reverseRecorded(original.scaled))
        assertEquals(0L, sumPoisha(listOf(11313L, reverseRecorded(11313L))))
        assertEquals("-৳92,23,37,20,36,85,47,758.08", formatTaka(Long.MIN_VALUE, false))
    }
}
