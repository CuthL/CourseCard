/*
 * FILE: CourseCardApplication.kt
 * WHAT: The app's starting point. Android creates this class once, before any screen opens,
 *       and it keeps the one shared AppContainer (the database and repository) for the whole app.
 * PART OF: App setup. It is named in AndroidManifest.xml.
 */

package com.example.coursecard

import android.app.Application
import com.example.coursecard.data.AppContainer

/** The app-wide object Android creates first. It holds [container], so every screen shares one database. */
class CourseCardApplication : Application() {
    // lateinit = filled in later (in onCreate below), but always before any screen uses it.
    lateinit var container: AppContainer

    // Runs once, when the app starts.
    override fun onCreate() {
        super.onCreate()
        // Build the shared container (database + repository) one time.
        container = AppContainer(this)
    }
}
