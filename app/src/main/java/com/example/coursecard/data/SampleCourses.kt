// Fake courses used only by the Android Studio previews. The running app reads real ones from the database.
package com.example.coursecard.data

import com.example.coursecard.model.Course
import com.example.coursecard.model.MeetingTime
import java.time.DayOfWeek
import java.time.LocalTime

object SampleCourses {
    val all: List<Course> = listOf(
        Course(
            code = "CSC 438", name = "Mobile Application Dev.", building = "1N", room = "115",
            meetings = listOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY).map {
                MeetingTime(it, LocalTime.of(16, 40), LocalTime.of(18, 20))  // 4:40 PM to 6:20 PM
            }
        ),
        Course(
            code = "MTH 230", name = "Calculus III", building = "2N", room = "001",
            meetings = listOf(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY).map {
                MeetingTime(it, LocalTime.of(19, 0), LocalTime.of(20, 40))  // 7:00 PM to 8:40 PM
            }
        )
    )
}
