package com.example.coursecard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import com.example.coursecard.data.AppSettingsStore
import com.example.coursecard.data.ThemePreference
import com.example.coursecard.navigation.CourseCardApp
import com.example.coursecard.ui.theme.CourseCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        @Suppress("DEPRECATION")
        val appVersion =
            packageManager.getPackageInfo(packageName, 0)
                .versionName ?: "Unknown"

        setContent {
            val settings = remember {
                AppSettingsStore(applicationContext)
            }

            val darkTheme = when (settings.themePreference) {
                ThemePreference.System -> isSystemInDarkTheme()
                ThemePreference.Light -> false
                ThemePreference.Dark -> true
            }

            CourseCardTheme(darkTheme = darkTheme) {
                CourseCardApp(
                    themePreference = settings.themePreference,
                    use24HourTime = settings.use24HourTime,
                    onThemeChange = settings::changeTheme,
                    onTimeFormatChange = settings::changeTimeFormat,
                    appVersion = appVersion
                )
            }
        }
    }
}