// One class the student is taking. The same blanks are saved for every course.
package com.example.coursecard.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Think of this as a blank index card: every course gets the same labeled blanks.
 * Each screen picks which blanks to show (My Courses shows days and times; Today also shows building and room).
 *
 * @Entity makes it a table in the phone's database: one row per course.
 */
@Entity(tableName = "courses")
data class Course(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,  // Row number. The database fills it in; 0 = not saved yet.
    val code: String,                   // "CSC 438"
    val name: String,                   // "Mobile Application Dev."
    val meetings: List<MeetingTime>,    // One per day, each with its own times (Mon 9:00 and Wed 11:00 can differ).
    val building: String,               // "1N"
    val room: String,                   // "115"
    val professorName: String = "",     // "Dr. Smith". Empty until the student types one.
    val officeHours: String = "",       // "Tuesday • 2:00 – 4:00 PM". Optional.
    val officeLocation: String = ""     // "1N 220". Optional.
)
