/*
 * FILE: Converters.kt
 * WHAT: Teaches the Room database to store a course's list of meetings. A list is not a plain value,
 *       so it is turned into one line of text when saved and rebuilt into a list when loaded.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import androidx.room.TypeConverter
import com.example.coursecard.model.MeetingTime
import java.time.DayOfWeek
import java.time.LocalTime

/** Room can only store simple values (numbers and text), so each list of meetings is saved as one text. */
class Converters {
    // Example: [Mon 9:00-10:15, Wed 11:00-12:15] is saved as "MONDAY 09:00-10:15;WEDNESDAY 11:00-12:15".
    // @TypeConverter marks the two functions Room calls when it saves or loads a Course.
    @TypeConverter
    // Saving: the list of meetings becomes one text, with ";" between meetings.
    fun meetingsToText(meetings: List<MeetingTime>): String =
        meetings.joinToString(";") { "${it.day} ${it.start}-${it.end}" }

    @TypeConverter
    // Loading: the text is split back into meetings (the filter skips an empty text, meaning no meetings).
    fun textToMeetings(text: String): List<MeetingTime> =
        text.split(";").filter { it.isNotEmpty() }.map {
            // "MONDAY 09:00-10:15" becomes day = "MONDAY" and times = "09:00-10:15".
            val (day, times) = it.split(" ")
            // "09:00-10:15" becomes start = "09:00" and end = "10:15".
            val (start, end) = times.split("-")
            // Turn the pieces of text back into a real day of the week and real times.
            MeetingTime(DayOfWeek.valueOf(day), LocalTime.parse(start), LocalTime.parse(end))
        }
}
