// Frame 3: everything about one course, with Edit and Delete buttons.
package com.example.coursecard.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.data.SampleCourses
import com.example.coursecard.model.Course
import com.example.coursecard.ui.common.scheduleLines

/** Delete asks "Are you sure?" first. */
@Composable
fun CourseDetailsScreen(course: Course, onEdit: () -> Unit, onDelete: () -> Unit, use24HourTime: Boolean = false) {
    // Whether the "Are you sure?" box is showing. remember = keep it while the screen redraws.
    var showDeleteDialog by remember { mutableStateOf(false) }
    val textColor = MaterialTheme.colorScheme.onSurface

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                Text(course.code, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                Text(course.name, fontSize = 18.sp)
            }
            DetailRow("LOCATION", "Building ${course.building} • Room ${course.room}")
            val meetingLines = scheduleLines(course.meetings, use24HourTime, fullDays = true)
            DetailRow("MEETING TIME", meetingLines.joinToString("\n"))
            DetailRow("PROFESSOR", course.professorName)
            // Office hours and location are optional, so they only show when the student filled them in.
            if (course.officeLocation.isNotBlank()) DetailRow("OFFICE", course.officeLocation)
            if (course.officeHours.isNotBlank()) DetailRow("OFFICE HOURS", course.officeHours)

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onEdit) { Text("Edit Course", color = textColor) }
                OutlinedButton(onClick = { showDeleteDialog = true }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
    if (showDeleteDialog) {
        DeleteCourseDialog(course.code, onConfirm = onDelete, onDismiss = { showDeleteDialog = false })
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun CourseDetailsScreenPreview() {
    MaterialTheme { CourseDetailsScreen(SampleCourses.all.first(), onEdit = {}, onDelete = {}) }
}
