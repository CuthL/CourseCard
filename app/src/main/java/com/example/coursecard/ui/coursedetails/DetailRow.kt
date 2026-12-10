/*
 * FILE: DetailRow.kt
 * WHAT: One line of the Course Details screen: a small gray label with the value under it.
 * PART OF: UI layer (what the student sees): Course Details screen.
 */

package com.example.coursecard.ui.coursedetails

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** A small gray label with the value under it, like "LOCATION" over "Building 1N • Room 115". */
@Composable
fun DetailRow(label: String, value: String) {
    // Column = stack the label and the value from top to bottom.
    Column {
        // Gray is used for the label so the value stands out. The color adapts to light and dark mode.
        val grayText = MaterialTheme.colorScheme.onSurfaceVariant
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = grayText)
        Text(value, fontSize = 18.sp)
    }
}
