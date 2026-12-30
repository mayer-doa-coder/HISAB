package io.github.mayerdoacoder.hisab.domain

import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

data class DatedEvent(
    val shopId: String,
    val occurredAt: Instant,
    val serverReceivedAt: Instant?,
    val calendarDate: LocalDate,
    val businessDate: LocalDate,
    val businessDayStart: LocalTime,
    val needsClockReview: Boolean,
)

/** Each change applies to the start of the named local date. Keep earlier versions for delayed sync. */
class ShopCalendar(
    val shopId: String,
    val zone: ZoneId,
    val initialStart: LocalTime = LocalTime.MIDNIGHT,
    changes: Map<LocalDate, LocalTime> = emptyMap(),
) {
    private val history = java.util.TreeMap(changes)

    init {
        require(shopId.isNotBlank())
        require(initialStart.second == 0 && initialStart.nano == 0)
        require(history.values.all { it.second == 0 && it.nano == 0 })
    }

    fun schedule(
        today: Instant,
        effectiveDate: LocalDate,
        start: LocalTime,
    ): ShopCalendar {
        require(effectiveDate > today.atZone(zone).toLocalDate())
        require(history.isEmpty() || effectiveDate > history.lastKey())
        return ShopCalendar(shopId, zone, initialStart, history + (effectiveDate to start))
    }

    private fun startFor(date: LocalDate): LocalTime = history.floorEntry(date)?.value ?: initialStart

    fun dateEvent(
        occurredAt: Instant,
        serverReceivedAt: Instant? = null,
        reportedDate: LocalDate? = null,
    ): DatedEvent {
        val localDate = occurredAt.atZone(zone).toLocalDate()
        val boundary = localDate.atTime(startFor(localDate)).atZone(zone).toInstant()
        val day = if (occurredAt < boundary) localDate.minusDays(1) else localDate
        return DatedEvent(
            shopId,
            occurredAt,
            serverReceivedAt,
            localDate,
            day,
            startFor(day),
            (serverReceivedAt != null && occurredAt > serverReceivedAt) || (reportedDate != null && reportedDate != day),
        )
    }

    fun isOverdue(
        dueDate: LocalDate?,
        unpaidPoisha: Long,
        now: Instant,
    ): Boolean {
        require(unpaidPoisha >= 0)
        return dueDate != null && unpaidPoisha > 0 && now.atZone(zone).toLocalDate() > dueDate
    }
}
