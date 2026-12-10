// Teaches Room how to save a course's meetings as text and read them back.
package com.example.coursecard.data

import androidx.room.TypeConverter
import com.example.coursecard.model.MeetingTime
import java.time.DayOfWeek
import java.time.LocalTime

/** Room only stores simple values, so the meetings are saved as one text and rebuilt when read back. */
class Converters {
    // [Mon 9:00-10:15, Wed 11:00-12:15] <-> "MONDAY 09:00-10:15;WEDNESDAY 11:00-12:15"
    @TypeConverter
    fun meetingsToText(meetings: List<MeetingTime>): String =
        meetings.joinToString(";") { "${it.day} ${it.start}-${it.end}" }

    @TypeConverter
    fun textToMeetings(text: String): List<MeetingTime> =
        text.split(";").filter { it.isNotEmpty() }.map {
            val (day, times) = it.split(" ")
            val (start, end) = times.split("-")
            MeetingTime(DayOfWeek.valueOf(day), LocalTime.parse(start), LocalTime.parse(end))
        }
}
