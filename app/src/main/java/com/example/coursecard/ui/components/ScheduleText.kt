/*
 * FILE: ScheduleText.kt
 * WHAT: Helper functions that turn times and meetings into the text the screens show, such as
 *       "4:40 – 6:20 PM" and "M/W • 4:40 – 6:20 PM". They have no screen of their own.
 * PART OF: UI layer (what the student sees): parts shared by several screens.
 */

package com.example.coursecard.ui.components

import com.example.coursecard.model.MeetingTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

// One letter or two for each day, Monday first, in the same order as Java's DayOfWeek.
private val shortDayNames = listOf("M", "T", "W", "Th", "F", "Sa", "Su")

// Writes a time using a pattern such as "h:mm a". Locale.US makes AM and PM look the same on every phone.
private fun LocalTime.at(pattern: String): String = format(DateTimeFormatter.ofPattern(pattern, Locale.US))

/** 4:40 PM, or 16:40 when the student picked the 24-hour clock in Settings. */
fun LocalTime.toDisplayText(use24HourTime: Boolean = false): String = at(if (use24HourTime) "HH:mm" else "h:mm a")

/** A time range such as "4:40 – 6:20 PM". AM or PM is written twice only when the two times differ. */
fun timeRange(start: LocalTime, end: LocalTime, use24HourTime: Boolean = false): String {
    // True when both times are before noon, or both are after, and the 12-hour clock is on.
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
    // Group the meetings that share a start and end time, then make one line of text for each group.
    meetings.groupBy { it.start to it.end }.map { (time, group) ->
        // The days in this group, in week order.
        val days = group.map { it.day }.sorted()
        // Either the full names ("Monday & Wednesday") or the short letters ("M/W").
        val dayText =
            if (fullDays) days.joinToString(" & ") { it.getDisplayName(TextStyle.FULL, Locale.US) }
            else days.joinToString("/") { shortDayNames[it.ordinal] }
        "$dayText • ${timeRange(time.first, time.second, use24HourTime)}"
    }
