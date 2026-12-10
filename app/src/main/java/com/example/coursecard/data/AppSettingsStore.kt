/*
 * FILE: AppSettingsStore.kt
 * WHAT: Remembers the student's Settings choices (light, dark or system theme, and 12- or 24-hour time)
 *       on the phone, so they are still there after the app is closed.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** The three theme choices on the Settings screen. [label] is the text shown next to each choice. */
enum class ThemePreference(val label: String) {
    System("Follow device settings"),
    Light("Light"),
    Dark("Dark")
}

/** Reads and writes the Settings choices in SharedPreferences, Android's small storage for settings. */
class AppSettingsStore(context: Context) {
    private val preferences =
        // The settings file is named "coursecard_settings". MODE_PRIVATE = only this app can open it.
        context.applicationContext.getSharedPreferences(
            "coursecard_settings",
            Context.MODE_PRIVATE
        )

    // The saved theme. mutableStateOf = when the value changes, every screen that reads it redraws.
    // It starts as the saved name ("System", "Light" or "Dark"), or System if nothing valid is saved.
    // private set = only this class can change it; other code calls changeTheme().
    var themePreference by mutableStateOf(
        ThemePreference.entries.firstOrNull {
            it.name == preferences.getString(
                "theme",
                ThemePreference.System.name
            )
        } ?: ThemePreference.System
    )
        private set

    // The saved clock style: false = 12-hour with AM/PM (the default), true = 24-hour.
    var use24HourTime by mutableStateOf(
        preferences.getBoolean("use_24_hour_time", false)
    )
        private set

    /** Remembers the new theme, on screen right away and in the settings file for next time. */
    fun changeTheme(value: ThemePreference) {
        themePreference = value

        preferences.edit()
            // apply() saves in the background, so the screen never waits for the write.
            .putString("theme", value.name)
            .apply()
    }

    /** Same as changeTheme, for the 12- or 24-hour clock choice. */
    fun changeTimeFormat(value: Boolean) {
        use24HourTime = value

        preferences.edit()
            .putBoolean("use_24_hour_time", value)
            .apply()
    }
}