// Turns times and meetings into the text the screens show. Shared by Courses, Details and Today.
package com.example.coursecard.ui.common

import com.example.coursecard.model.MeetingTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private val shortDayNames = listOf("M", "T", "W", "Th", "F", "Sa", "Su")  // Monday first, like DayOfWeek

private fun LocalTime.at(pattern: String): String = format(DateTimeFormatter.ofPattern(pattern, Locale.US))

/** 4:40 PM, or 16:40 when the student picked the 24-hour clock in Settings. */
fun LocalTime.toDisplayText(use24HourTime: Boolean = false): String = at(if (use24HourTime) "HH:mm" else "h:mm a")

/** 4:40 PM to 6:20 PM -> "4:40 – 6:20 PM". Shows AM/PM twice only when they differ. */
fun timeRange(start: LocalTime, end: LocalTime, use24HourTime: Boolean = false): String {
    val sameHalfOfDay = !use24HourTime && (start.hour < 12) == (end.hour < 12)
    val startText = if (sameHalfOfDay) start.at("h:mm") else start.toDisplayText(use24HourTime)
    return "$startText – ${end.toDisplayText(use24HourTime)}"
}

/**
 * One line for each group of days that share a time: "M/W • 4:40 – 6:20 PM".
 * With fullDays the days are spelled out: "Monday & Wednesday • 4:40 – 6:20 PM".
 */
fun scheduleLines(
    meetings: List<MeetingTime>, use24HourTime: Boolean = false, fullDays: Boolean = false
): List<String> =
    meetings.groupBy { it.start to it.end }.map { (time, group) ->
        val days = group.map { it.day }.sorted()
        val dayText =
            if (fullDays) days.joinToString(" & ") { it.getDisplayName(TextStyle.FULL, Locale.US) }
            else days.joinToString("/") { shortDayNames[it.ordinal] }
        "$dayText • ${timeRange(time.first, time.second, use24HourTime)}"
    }
