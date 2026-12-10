/*
 * FILE: SettingsScreen.kt
 * WHAT: The Settings screen, opened with the gear in the top bar: the theme (System, Light or Dark),
 *       the time format (12-hour or 24-hour) and an About section with the app version.
 * PART OF: UI layer (what the student sees): Settings screen.
 */

package com.example.coursecard.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coursecard.data.ThemePreference
import com.example.coursecard.ui.theme.CourseCardTheme


/**
 * The Settings screen. It does not save anything itself: it shows the current choices and calls
 * onThemeChange or onTimeFormatChange when the student picks another one. MainActivity saves them.
 */
@Composable
fun SettingsScreen(
    themePreference: ThemePreference,
    use24HourTime: Boolean,
    onThemeChange: (ThemePreference) -> Unit,
    onTimeFormatChange: (Boolean) -> Unit,
    appVersion: String
) {
    // Surface = a background panel that fills the screen.
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            // verticalScroll lets the page scroll on a short screen. spacedBy = an equal gap between the items.
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                // Section 1: Appearance (light or dark).
                text = "Appearance",
                style = MaterialTheme.typography.titleLarge
            )

            Text("Choose how CourseCard looks.")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
            ) {
                // One row for each choice (System, Light, Dark). Pressing anywhere on the row picks it, and the round
                // button only shows the choice. Role.RadioButton and selectableGroup tell screen readers it is a radio
                // group.
                ThemePreference.entries.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = themePreference == option,
                                onClick = {
                                    onThemeChange(option)
                                },
                                role = Role.RadioButton
                            )
                            .heightIn(min = 48.dp)
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = themePreference == option,
                            onClick = null
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(option.label)
                    }
                }
            }

            HorizontalDivider()

            Text(
                // Section 2: Time format.
                text = "Time format",
                style = MaterialTheme.typography.titleLarge
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
            ) {
                // The same kind of row for the time format: false = 12-hour clock, true = 24-hour clock.
                listOf(false, true).forEach { use24 ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = use24HourTime == use24,
                                onClick = {
                                    onTimeFormatChange(use24)
                                },
                                role = Role.RadioButton
                            )
                            .heightIn(min = 48.dp)
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = use24HourTime == use24,
                            onClick = null
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = if (use24) {
                                "24-hour (16:40)"
                            } else {
                                "12-hour (4:40 PM)"
                            }
                        )
                    }
                }
            }

            HorizontalDivider()

            Text(
                // Section 3: About.
                text = "About",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "CourseCard",
                style = MaterialTheme.typography.titleMedium
            )

            Text("Your courses and daily class schedule in one place.")

            Text("Version $appVersion")
        }
    }
}

// Previews = the pictures Android Studio draws next to the code: one in light mode, one in dark mode.
@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    CourseCardTheme {
        SettingsScreen(
            themePreference = ThemePreference.System,
            use24HourTime = false,
            onThemeChange = {},
            onTimeFormatChange = {},
            appVersion = "1.0"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenDarkPreview() {
    CourseCardTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        SettingsScreen(
            themePreference = ThemePreference.Dark,
            use24HourTime = true,
            onThemeChange = {},
            onTimeFormatChange = {},
            appVersion = "1.0"
        )
    }
}