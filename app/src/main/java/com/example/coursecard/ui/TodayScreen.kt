package com.example.coursecard.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.data.Datasource
import com.example.coursecard.model.Course
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import androidx.compose.runtime.remember


@Composable
fun TodayScreen(
    courses: List<Course>,
    now: LocalDateTime = LocalDateTime.now(),
    use24HourTime: Boolean = false
) {
    val today = now.toLocalDate()
    val currentTime = now.toLocalTime()

    // Start with the normal weekday schedule.
    val todaysCourses = courses
        .filter { today.dayOfWeek in it.meetingDays }
        .sortedBy { it.startTime }

    // Only classes that have not started yet.
    val upcomingCourses = todaysCourses.filter {
        !it.startTime.isBefore(currentTime)
    }

    val nextCourse = upcomingCourses.firstOrNull()
    val laterCourses = upcomingCourses.drop(1)

    val dateFormatter =
        DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.US)

    val timeFormatter = DateTimeFormatter.ofPattern(
        if (use24HourTime) "HH:mm" else "h:mm a",
        Locale.US
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Today's Schedule",
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = today.format(dateFormatter),
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            if (nextCourse != null) {
                Text(
                    text = "NEXT CLASS",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(12.dp))

                ScheduleCourseCard(
                    courseCode = nextCourse.code,
                    courseTitle = nextCourse.name,
                    time = "${nextCourse.startTime.format(timeFormatter)} – " +
                            nextCourse.endTime.format(timeFormatter),
                    location =
                        "Building ${nextCourse.building} • Room ${nextCourse.room}"
                )
            } else {
                Text(
                    text = if (todaysCourses.isEmpty()) {
                        "No classes scheduled today"
                    } else {
                        "No more upcoming classes today"
                    },
                    fontSize = 18.sp
                )
            }

            if (laterCourses.isNotEmpty()) {
                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = "LATER TODAY",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                laterCourses.forEach { course ->
                    Spacer(modifier = Modifier.height(12.dp))

                    ScheduleCourseCard(
                        courseCode = course.code,
                        time = "${course.startTime.format(timeFormatter)} – " +
                                course.endTime.format(timeFormatter),
                        location =
                            "Building ${course.building} • Room ${course.room}"
                    )
                }
            }
        }
    }
}

@Composable
fun ScheduleCourseCard(
    courseCode: String,
    time: String,
    location: String,
    courseTitle: String? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = courseCode,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )

            if (courseTitle != null) {
                Text(text = courseTitle, fontSize = 18.sp)
            }

            Text(text = time, fontSize = 18.sp)
            Text(text = location, fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
fun TodayScreenPreview() {
    MaterialTheme {
        TodayScreen(
            courses = Datasource().loadCourses(),
            now = LocalDateTime.of(2026, 11, 16, 12, 0)
        )
    }
}