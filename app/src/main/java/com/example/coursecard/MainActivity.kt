/*
 * FILE: MainActivity.kt
 * WHAT: The only Android screen (Activity) in the app. It reads the saved theme and time-format
 *       choices, then shows CourseCardApp, which swaps between the app's screens.
 * PART OF: App setup. It is the entry point named in AndroidManifest.xml.
 */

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

/** Android opens this first. Everything the student sees is drawn inside setContent (Jetpack Compose). */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // The version name from build.gradle.kts (for example "1.0"). The Settings screen shows it.
        @Suppress("DEPRECATION")
        val appVersion =
            packageManager.getPackageInfo(packageName, 0)
                .versionName ?: "Unknown"

        setContent {
            // remember = keep the same settings object when the screen redraws, instead of making a new one each time.
            val settings = remember {
                AppSettingsStore(applicationContext)
            }

            // Decide dark or light. "System" follows the phone's own dark mode setting.
            val darkTheme = when (settings.themePreference) {
                ThemePreference.System -> isSystemInDarkTheme()
                ThemePreference.Light -> false
                ThemePreference.Dark -> true
            }

            // Give everything inside the app's colors and fonts.
            CourseCardTheme(darkTheme = darkTheme) {
                // The whole app. The settings and their change handlers are passed down to the screens that need them.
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