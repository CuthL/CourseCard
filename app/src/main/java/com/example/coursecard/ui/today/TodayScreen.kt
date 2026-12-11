/*
 * FILE: TodayScreen.kt
 * WHAT: The Today screen, the first screen when the app opens: the next class first, then the rest of
 *       today's classes in time order.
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.data.SampleCourses
import com.example.coursecard.model.Course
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
    val todays = courses.mapNotNull { c -> c.meetings.firstOrNull { it.day == today.dayOfWeek }?.let { c to it } }
        .sortedBy { it.second.start }
    // Classes that have not ended yet. The first is the one on now or the next one; the rest are later today.
    val upcoming = todays.filter { clock.toLocalTime().isBefore(it.second.end) }
    val next = upcoming.firstOrNull()

    // Surface = the background panel. The Column stacks everything from top to bottom and scrolls if it is long.
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text("Today's Schedule", fontSize = 22.sp, fontWeight = FontWeight.Medium)
            Text(today.format(DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)), fontSize = 18.sp)
            Spacer(Modifier.height(28.dp))

            // No upcoming class: say why. Otherwise show the next class as a card.
            if (next == null) {
                val message = if (todays.isEmpty()) "No classes scheduled today" else "No more upcoming classes today"
                Text(message, fontSize = 18.sp)
            } else {
                SectionLabel(if (clock.toLocalTime().isBefore(next.second.start)) "NEXT CLASS" else "IN PROGRESS")
                Spacer(Modifier.height(12.dp))
                TodayClassCard(next.first, next.second, use24HourTime, showName = true)
            }

            // More classes later today: one card for each, without the course name.
            if (upcoming.size > 1) {
                Spacer(Modifier.height(28.dp))
                SectionLabel("LATER TODAY")
                upcoming.drop(1).forEach { (course, meeting) ->
                    Spacer(Modifier.height(12.dp))
                    TodayClassCard(course, meeting, use24HourTime, showName = false)
                }
            }
        }
    }
}

/** A small bold heading, such as "NEXT CLASS". */
@Composable
private fun SectionLabel(text: String) = Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

// Preview = the picture Android Studio draws next to the code. It uses made-up courses and a fixed date.
@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun TodayScreenPreview() {
    MaterialTheme { TodayScreen(SampleCourses.all, now = LocalDateTime.of(2026, 11, 16, 12, 0)) }
}
