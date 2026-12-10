// The database file on the phone.
package com.example.coursecard.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.coursecard.model.Course

/** One table, "courses", filled from the Course class. Version 2 = each day has its own time. */
@Database(entities = [Course::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class CourseDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao
}
