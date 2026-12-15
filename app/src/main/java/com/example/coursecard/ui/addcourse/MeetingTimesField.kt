/*
 * FILE: MeetingTimesField.kt
 * WHAT: The "Meeting days" part of the course form: day chips (Monday to Saturday), then a Start and End
 *       button for each chosen day. Also converts between the form's picks and the meetings that get saved.
 * PART OF: UI layer (what the student sees): Add Course and Edit Course screens.
 */

package com.example.coursecard.ui.addcourse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coursecard.model.MeetingTime
import com.example.coursecard.ui.theme.AppText
import java.time.DayOfWeek
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale

/**
 * What the form holds while the student is picking: each chosen day with its start and end,
 * which may still be empty. (typealias = a short name for a long type.)
 */
typealias TimesByDay = Map<DayOfWeek, Pair<LocalTime?, LocalTime?>>

/** A saved course's meetings as form picks. A new course (null) starts with no days. */
fun List<MeetingTime>?.toTimesByDay(): TimesByDay = orEmpty().associate { it.day to (it.start to it.end) }

/** The form's picks as meetings to save, or null while a time is empty or an end is not after its start. */
fun TimesByDay.toMeetings(): List<MeetingTime>? {
    // "?: return null" = stop and return null as soon as any chosen day is missing a time.
    val meetings = toSortedMap().map { (day, t) -> MeetingTime(day, t.first ?: return null, t.second ?: return null) }
    // Keep the list only if it has at least one meeting and every end is after its start.
    return meetings.takeIf { list -> list.isNotEmpty() && list.all { it.end > it.start } }
}

/** Sets one time on one day. Other days take it too, but only where their same time is still blank. */
private fun TimesByDay.withTime(day: DayOfWeek, isStart: Boolean, time: LocalTime): TimesByDay = mapValues { (d, t) ->
    // Take this day's start and end apart, so one of them can be replaced.
    val (start, end) = t
    val isThisDay = d == day
    if (isStart) (if (isThisDay || start == null) time else start) to end
    else start to (if (isThisDay || end == null) time else end)
}

/**
 * Tap a day chip to turn that day on or off. Each chosen day gets its own Start and End buttons,
 * so Monday and Wednesday can have different times. FlowRow moves chips to a new line when they don't fit.
 * use24HourTime makes the Start and End buttons show 24-hour time instead of AM and PM.
 */
@Composable
fun MeetingTimesField(times: TimesByDay, use24HourTime: Boolean, onChange: (TimesByDay) -> Unit) {
    Text("Meeting days", color = MaterialTheme.colorScheme.onSurfaceVariant)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        // One chip for each day from Monday to Saturday (take(6) leaves out Sunday).
        DayOfWeek.entries.take(6).forEach { day ->
            // FilterChip = a small button that is either on or off. It is on when the day is already chosen.
            FilterChip(
                selected = day in times,
                onClick = {
                    // A newly chosen day starts with the same times as the first chosen day.
                    val firstTimes = times.values.firstOrNull() ?: (null to null)
                    onChange(if (day in times) times - day else times + (day to firstTimes))
                },
                label = { Text(day.getDisplayName(TextStyle.SHORT, Locale.US)) }
            )
        }
    }
    // One row for each chosen day, in week order: the day name, then its Start and End buttons.
    for ((day, pair) in times.toSortedMap()) {
        val (start, end) = pair
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(day.getDisplayName(TextStyle.SHORT, Locale.US), Modifier.width(40.dp))
            TimeButton(
                "Start", start, { onChange(times.withTime(day, true, it)) }, use24HourTime, Modifier.weight(1f)
            )
            TimeButton(
                "End", end, { onChange(times.withTime(day, false, it)) }, use24HourTime, Modifier.weight(1f)
            )
        }
        // Warn when this day's end is not after its start.
        if (start != null && end != null && end <= start) {
            Text("End time must be after the start time.", color = MaterialTheme.colorScheme.error)
        }
    }
    // A hint, shown only when more than one day is chosen.
    if (times.size > 1) {
        Text(
            "A time you pick fills the other days' empty times. Change any day to make it different.",
            style = AppText.small
        )
    }
}
