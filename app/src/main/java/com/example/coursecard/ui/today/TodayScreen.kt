/*
 * FILE: TodayScreen.kt
 * WHAT: The Today screen, the first screen when the app opens: the next class first, then the rest of
 *       today's classes in time order. When no class is left today, it lists the classes of the next few days.
 * PART OF: UI layer (what the student sees): Today screen.
 */

package com.example.coursecard.ui.today

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coursecard.data.SampleCourses
import com.example.coursecard.model.Course
import com.example.coursecard.model.MeetingTime
import com.example.coursecard.ui.theme.AppText
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.delay

/**
 * The Today screen. "now" is a parameter so a preview can pretend it is another day and time.
 */
@Composable
fun TodayScreen(courses: List<Course>, now: LocalDateTime = LocalDateTime.now(), use24HourTime: Boolean = false) {
    // The clock this screen uses. It starts at "now" and is refreshed every 30 seconds, so a class that has ended
    // leaves the screen by itself and the next one moves up.
    var clock by remember { mutableStateOf(now) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(30_000)
            clock = LocalDateTime.now()
        }
    }
    // The date of the clock. It tells us which day of the week it is.
    val today = clock.toLocalDate()
    // Each course that meets today, paired with today's own start and end times, earliest first.
    val todays = classesOn(courses, today)
    // Classes that have not ended yet. The first is the one on now or the next one; the rest are later today.
    val upcoming = todays.filter { clock.toLocalTime().isBefore(it.second.end) }
    val next = upcoming.firstOrNull()

    // Surface = the background panel. The Column stacks everything from top to bottom and scrolls if it is long.
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text("Today's Schedule", style = AppText.heading)
            Text(today.format(dateFormat), style = AppText.body)
            Spacer(Modifier.height(28.dp))

            // No upcoming class: say why and list the coming days that have classes. Otherwise show the next class.
            if (next == null) {
                // The days after today that have classes, in date order. A day with no classes is left out.
                val comingDays = (1L..PREVIEW_DAYS).map { today.plusDays(it) }
                    .associateWith { classesOn(courses, it) }.filterValues { it.isNotEmpty() }
                // Every saved course has at least one meeting, so the list is empty only when no course is saved yet.
                // The title says why no card is shown. The grey line says what to do, or what the list below is.
                val (title, hint) = when {
                    comingDays.isEmpty() -> "No classes yet" to "Tap Courses below, then + ADD COURSE to add one."
                    todays.isEmpty() -> "No classes today" to "Here are your upcoming classes."
                    else -> "No more classes today" to "Here are your upcoming classes."
                }
                Text(title, style = AppText.heading)
                Spacer(Modifier.height(4.dp))
                Text(hint, style = AppText.body, color = MaterialTheme.colorScheme.onSurfaceVariant)
                comingDays.forEach { (date, classes) ->
                    // Capitals, like NEXT CLASS. "Tomorrow" is easier to read than tomorrow's weekday.
                    val label = if (date == today.plusDays(1)) "Tomorrow, ${date.format(monthDayFormat)}"
                    else date.format(dateFormat)
                    ClassSection(label.uppercase(), classes, use24HourTime)
                }
            } else {
                SectionLabel(if (clock.toLocalTime().isBefore(next.second.start)) "NEXT CLASS" else "IN PROGRESS")
                Spacer(Modifier.height(12.dp))
                TodayClassCard(next.first, next.second, use24HourTime, showName = true)
            }

            // More classes later today: one card for each, without the course name.
            if (upcoming.size > 1) ClassSection("LATER TODAY", upcoming.drop(1), use24HourTime)
        }
    }
}

// How a date is written on this screen, such as "Tuesday, December 15" or, for tomorrow, "December 15".
// Locale.US keeps the names in English.
private val dateFormat = DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)
private val monthDayFormat = DateTimeFormatter.ofPattern("MMMM d", Locale.US)

// How many days after today the list looks at when no class is left today.
private const val PREVIEW_DAYS = 7L

/** The classes that meet on a date, each with that day's own start and end times, earliest first. */
private fun classesOn(courses: List<Course>, date: LocalDate): List<Pair<Course, MeetingTime>> =
    courses.mapNotNull { c -> c.meetings.firstOrNull { it.day == date.dayOfWeek }?.let { c to it } }
        .sortedBy { it.second.start }

/** One card for each class, without the course name, each 12 dp below the one before it. */
@Composable
private fun ClassCards(classes: List<Pair<Course, MeetingTime>>, use24HourTime: Boolean) {
    classes.forEach { (course, meeting) ->
        Spacer(Modifier.height(12.dp))
        TodayClassCard(course, meeting, use24HourTime, showName = false)
    }
}

/** A bold label with one card for each class under it, 28 dp below whatever comes before. */
@Composable
private fun ClassSection(label: String, classes: List<Pair<Course, MeetingTime>>, use24HourTime: Boolean) {
    Spacer(Modifier.height(28.dp))
    SectionLabel(label)
    ClassCards(classes, use24HourTime)
}

/** A small bold heading, such as "NEXT CLASS". It is marked as a heading so a screen reader can jump between them. */
@Composable
private fun SectionLabel(text: String) =
    Text(text, modifier = Modifier.semantics { heading() }, style = AppText.label)

// Preview = the picture Android Studio draws next to the code. It uses made-up courses and a fixed date.
@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun TodayScreenPreview() {
    MaterialTheme { TodayScreen(SampleCourses.all, now = LocalDateTime.of(2026, 11, 16, 12, 0)) }
}
