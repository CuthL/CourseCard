// The bar at the bottom of every screen: Today / Courses / Calendar, with the screen you're on in bold.
package com.example.coursecard.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val tabs = listOf(CourseCardScreen.Today, CourseCardScreen.Courses, CourseCardScreen.Calendar)

@Composable
fun CourseCardBottomBar(currentScreen: CourseCardScreen, isCompact: Boolean, onTabClick: (CourseCardScreen) -> Unit) {
    val lineColor = MaterialTheme.colorScheme.onSurface
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal))
            .padding(horizontal = 24.dp)
    ) {
        HorizontalDivider(color = lineColor)
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = if (isCompact) 0.dp else 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEach { tab ->
                TextButton(onClick = { onTabClick(tab) }) {
                    val weight = if (tab == currentScreen) FontWeight.Bold else FontWeight.Normal
                    Text(text = tab.name, color = lineColor, fontWeight = weight)
                }
            }
        }
    }
}
