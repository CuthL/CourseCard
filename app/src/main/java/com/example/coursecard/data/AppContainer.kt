// Builds the database once and hands the repository to whoever needs it. Same job as in Week 12.
package com.example.coursecard.data

import android.content.Context
import androidx.room.Room

class AppContainer(context: Context) {
    val coursesRepository: CoursesRepository by lazy {
        // Version 1 had one time for all days. Changing the table clears the old test data once.
        val database = Room.databaseBuilder(context, CourseDatabase::class.java, "course_database")
            .fallbackToDestructiveMigration(true)
            .build()
        OfflineCoursesRepository(database.courseDao())
    }
}
