/*
 * FILE: CourseListCard.kt
 * WHAT: One course as a card in the My Courses list: its code, its name and its meeting times.
 *       Pressing the card opens that course's details.
 * PART OF: UI layer (what the student sees): My Courses screen.
 */

package com.example.coursecard.ui.courses

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coursecard.model.Course
import com.example.coursecard.ui.components.scheduleLines
import com.example.coursecard.ui.theme.AppText

/**
 * One course in the list: code, name, then one line like "M/W • 4:40 – 6:20 PM" for each group of days
 * that share a time. Pressing the card calls onClick.
 */
@Composable
fun CourseListCard(course: Course, use24HourTime: Boolean, onClick: () -> Unit) {
    Card(
        // clickable makes the whole card pressable.
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.code, style = AppText.heading)
            Text(course.name, style = AppText.body)
            // One line of text for each group of days that share a time (see ScheduleText.kt).
            scheduleLines(course.meetings, use24HourTime).forEach { Text(it, style = AppText.body) }
        }
    }
}
