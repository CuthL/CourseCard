package com.example.coursecard

import android.app.Application
import com.example.coursecard.data.AppContainer

/** Starts before any screen. Keeps the container so every screen shares the same database. */
class CourseCardApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
