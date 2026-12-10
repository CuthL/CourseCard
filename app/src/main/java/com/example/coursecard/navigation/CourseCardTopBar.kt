/*
 * FILE: CourseCardTopBar.kt
 * WHAT: The bar at the top of every screen: the screen's title on the left, a Settings gear on the right,
 *       and a line underneath.
 * PART OF: Navigation (moving between screens).
 */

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** The top bar. onSettingsClick is called when the gear is pressed. isCompact = true when the phone is sideways. */
@Composable
fun CourseCardTopBar(title: String, isCompact: Boolean, onSettingsClick: () -> Unit) {
    val lineColor = MaterialTheme.colorScheme.onSurface
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            // Keep the bar clear of the status bar, the camera cutout and the screen edges.
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
            .padding(horizontal = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = if (isCompact) 0.dp else 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // The title, then the gear button (pushed to the far right by SpaceBetween).
            Text(text = title, fontSize = 24.sp, fontWeight = FontWeight.Medium)
            IconButton(onClick = onSettingsClick) {
                // contentDescription is read aloud by screen readers, for people who cannot see the icon.
                Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = lineColor)
            }
        }
        HorizontalDivider(color = lineColor)
    }
}
