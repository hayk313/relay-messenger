package com.haykbaghdasaryan.relay.feature.chatlist

import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.temporal.ChronoUnit
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.time.toJavaInstant

private const val DAYS_SHOWN_AS_WEEKDAY = 6L

private val timeFormatter = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)
private val weekdayFormatter = DateTimeFormatter.ofPattern("EEE")
private val dateFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)

/** "14:32" today, "Tue" within the last week, a short date otherwise. */
internal fun formatChatTime(
    instant: Instant,
    now: Instant = Clock.System.now(),
    zone: ZoneId = ZoneId.systemDefault(),
): String {
    val date = instant.toJavaInstant().atZone(zone)
    val daysAgo = ChronoUnit.DAYS.between(date.toLocalDate(), now.toJavaInstant().atZone(zone).toLocalDate())
    val formatter = when {
        daysAgo == 0L -> timeFormatter
        daysAgo <= DAYS_SHOWN_AS_WEEKDAY -> weekdayFormatter
        else -> dateFormatter
    }
    return date.format(formatter)
}
