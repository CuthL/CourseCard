/*
 * FILE: Course.kt
 * WHAT: The shape of one course: its code, name, meetings, building, room and optional professor details.
 *       The same class is also one row in the database.
 * PART OF: Model (the app's data).
 */

package com.example.coursecard.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * One course the student is taking. Every course has the same fields, like a form with the same blanks.
 * Each screen shows the fields it needs (for example, Today also shows the building and room).
 * @Entity tells Room to make a table named "courses" in which each Course is one row.
 */
@Entity(tableName = "courses")
data class Course(
    // The row number (the primary key). The database fills it in; 0 means the course is not saved yet.
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val code: String,                   // "CSC 438"
    val name: String,                   // "Mobile Application Dev."
    val meetings: List<MeetingTime>,    // One per day, each with its own times (Mon 9:00 and Wed 11:00 can differ).
    val building: String,               // "1N"
    val room: String,                   // "115"
    val professorName: String = "",     // "Dr. Smith". Empty until the student types one.
    val officeHours: String = "",       // "Tuesday • 2:00 – 4:00 PM". Optional.
    val officeLocation: String = ""     // "1N 220". Optional.
)
