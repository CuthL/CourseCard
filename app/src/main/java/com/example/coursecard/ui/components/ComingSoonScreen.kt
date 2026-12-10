/*
 * FILE: ComingSoonScreen.kt
 * WHAT: A placeholder page for a screen that is not built yet (today: Calendar), so no button leads nowhere.
 * PART OF: UI layer (what the student sees): parts shared by several screens.
 */

package com.example.coursecard.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

/** Shows "<name> is coming soon" in the middle of the screen. sp = the unit for text size. */
@Composable
fun ComingSoonScreen(name: String) {
    // Surface = a background panel that fills the screen. The colors follow light or dark mode.
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        // Box with contentAlignment = Center puts its content in the middle.
        Box(contentAlignment = Alignment.Center) { Text("$name is coming soon", fontSize = 18.sp) }
    }
}
