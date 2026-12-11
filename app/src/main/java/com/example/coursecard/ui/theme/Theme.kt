/*
 * FILE: Theme.kt
 * WHAT: The app's theme: it chooses the colors for light or dark mode and gives them, with the text styles,
 *       to every screen. MainActivity wraps the whole app in CourseCardTheme.
 * PART OF: UI layer (what the student sees): theme (colors and text styles).
 */

package com.example.coursecard.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// The colors used in dark mode when the phone's own wallpaper colors are not used (see dynamicColor below).
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

// The same for light mode.
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

/**
 * Sets the colors and text styles for everything inside content. darkTheme says light or dark mode.
 * dynamicColor = true means phones with Android 12 or newer use colors taken from the wallpaper;
 * older phones use the two color schemes above.
 */
@Composable
fun CourseCardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color (colors taken from the wallpaper) only exists on Android 12 and newer.
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    // Choose the colors: the wallpaper colors if allowed and available, otherwise the dark or light scheme.
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Status bar icons (clock, battery): dark on a light screen, light on a dark screen, so they stay visible.
    // isInEditMode is true in Android Studio's preview, where there is no real window.
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    // MaterialTheme makes the colors and text styles available to every screen drawn inside content.
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}