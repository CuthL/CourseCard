// Frame 1: today's classes. The next class first, then the rest of today in time order.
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

@Composable
fun TodayScreen(courses: List<Course>, now: LocalDateTime = LocalDateTime.now(), use24HourTime: Boolean = false) {
    val today = now.toLocalDate()
    // Each course that meets today, paired with today's own start and end times, earliest first.
    val todays = courses.mapNotNull { c -> c.meetings.firstOrNull { it.day == today.dayOfWeek }?.let { c to it } }
        .sortedBy { it.second.start }
    // Only classes that have not started yet. The first is the next class; the rest are later today.
    val upcoming = todays.filter { !it.second.start.isBefore(now.toLocalTime()) }
    val next = upcoming.firstOrNull()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text("Today's Schedule", fontSize = 22.sp, fontWeight = FontWeight.Medium)
            Text(today.format(DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)), fontSize = 18.sp)
            Spacer(Modifier.height(28.dp))

            if (next == null) {
                val message = if (todays.isEmpty()) "No classes scheduled today" else "No more upcoming classes today"
                Text(message, fontSize = 18.sp)
            } else {
                SectionLabel("NEXT CLASS")
                Spacer(Modifier.height(12.dp))
                TodayClassCard(next.first, next.second, use24HourTime, showName = true)
            }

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

@Composable
private fun SectionLabel(text: String) = Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun TodayScreenPreview() {
    MaterialTheme { TodayScreen(SampleCourses.all, now = LocalDateTime.of(2026, 11, 16, 12, 0)) }
}
