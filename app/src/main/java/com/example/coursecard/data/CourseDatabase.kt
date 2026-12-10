/*
 * FILE: CourseDatabase.kt
 * WHAT: The database file on the phone. It says which tables exist (just "courses")
 *       and which converter Room uses to store a course's meetings.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.coursecard.model.Course

/**
 * The app's database. The "courses" table has one row for each Course.
 * Room needs the version number to go up whenever the table's columns change.
 * exportSchema = false: do not save a copy of the table layout in the project (not needed here).
 */
@Database(entities = [Course::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class CourseDatabase : RoomDatabase() {
    // Room writes this function. The rest of the app uses it to reach the courses table.
    abstract fun courseDao(): CourseDao
}
