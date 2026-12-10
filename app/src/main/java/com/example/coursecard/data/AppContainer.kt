/*
 * FILE: AppContainer.kt
 * WHAT: Creates the database and the repository one time and shares them with the rest of the app.
 *       A "container" is just the place that builds and holds the app's shared objects.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import android.content.Context
import androidx.room.Room

/** Holds the objects the whole app shares. CourseCardApplication creates one when the app starts. */
class AppContainer(context: Context) {
    // by lazy = built the first time a screen asks for it, then reused.
    val coursesRepository: CoursesRepository by lazy {
        // Open the database file "course_database" on the phone, or create it the first time.
        val database = Room.databaseBuilder(context, CourseDatabase::class.java, "course_database")
            // If the table layout changes between app versions, delete the old data and start fresh.
            // That is fine while the app is being built. A published app would convert the old data instead.
            .fallbackToDestructiveMigration(true)
            .build()
        // The repository is the only thing screens talk to. It uses the DAO to read and write the database.
        OfflineCoursesRepository(database.courseDao())
    }
}
