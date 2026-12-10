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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.model.Course
import com.example.coursecard.ui.components.scheduleLines

/**
 * One course in the list: code, name, then one line like "M/W • 4:40 – 6:20 PM" for each group of days
 * that share a time. Pressing the card calls onClick.
 */
@Composable
fun CourseListCard(course: Course, use24HourTime: Boolean, onClick: () -> Unit) {
    Card(
        // clickable makes the whole card pressable.
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.code, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            Text(course.name, fontSize = 18.sp)
            // One line of text for each group of days that share a time (see ScheduleText.kt).
            scheduleLines(course.meetings, use24HourTime).forEach { Text(it, fontSize = 18.sp) }
        }
    }
}
