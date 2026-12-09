package com.example.coursecard.data

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class ThemePreference(val label: String) {
    System("Follow device settings"),
    Light("Light"),
    Dark("Dark")
}

class AppSettingsStore(context: Context) {
    private val preferences =
        context.applicationContext.getSharedPreferences(
            "coursecard_settings",
            Context.MODE_PRIVATE
        )

    var themePreference by mutableStateOf(
        ThemePreference.entries.firstOrNull {
            it.name == preferences.getString(
                "theme",
                ThemePreference.System.name
            )
        } ?: ThemePreference.System
    )
        private set

    var use24HourTime by mutableStateOf(
        preferences.getBoolean("use_24_hour_time", false)
    )
        private set

    fun changeTheme(value: ThemePreference) {
        themePreference = value

        preferences.edit()
            .putString("theme", value.name)
            .apply()
    }

    fun changeTimeFormat(value: Boolean) {
        use24HourTime = value

        preferences.edit()
            .putBoolean("use_24_hour_time", value)
            .apply()
    }
}