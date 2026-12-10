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


@Composable
fun SettingsScreen(
    themePreference: ThemePreference,
    use24HourTime: Boolean,
    onThemeChange: (ThemePreference) -> Unit,
    onTimeFormatChange: (Boolean) -> Unit,
    appVersion: String
) {
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Appearance",
                style = MaterialTheme.typography.titleLarge
            )

            Text("Choose how CourseCard looks.")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
            ) {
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
                text = "Time format",
                style = MaterialTheme.typography.titleLarge
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
            ) {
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