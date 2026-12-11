/*
 * FILE: CourseDetailsScreen.kt
 * WHAT: The Course Details screen: everything about one course, with Edit and Delete buttons. Also holds
 *       DetailRow (a label with its value) and the "Are you sure?" box for Delete, which only this screen uses.
 * PART OF: UI layer (what the student sees): Course Details screen.
 */

package com.example.coursecard.ui.coursedetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.data.SampleCourses
import com.example.coursecard.model.Course
import com.example.coursecard.ui.components.scheduleLines

/**
 * The Course Details screen. onEdit opens the form filled in with this course.
 * onDelete removes the course, but only after the student confirms in the "Are you sure?" box.
 */
@Composable
fun CourseDetailsScreen(course: Course, onEdit: () -> Unit, onDelete: () -> Unit, use24HourTime: Boolean = false) {
    // Whether the "Are you sure?" box is showing. rememberSaveable = keep it while the screen redraws and when the phone turns.
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }
    val textColor = MaterialTheme.colorScheme.onSurface

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // The course code, with its name under it.
            Column {
                Text(course.code, fontSize = 22.sp, fontWeight = FontWeight.Medium)
                Text(course.name, fontSize = 18.sp)
            }
            // Each DetailRow is a small gray label with its value under it (DetailRow is defined below).
            DetailRow("LOCATION", "Building ${course.building} • Room ${course.room}")
            // fullDays = true spells the days out, for example "Monday & Wednesday • 4:40 – 6:20 PM".
            val meetingLines = scheduleLines(course.meetings, use24HourTime, fullDays = true)
            DetailRow("MEETING TIME", meetingLines.joinToString("\n"))
            DetailRow("PROFESSOR", course.professorName)
            // Office hours and location are optional, so they only show when the student filled them in.
            if (course.officeLocation.isNotBlank()) DetailRow("OFFICE", course.officeLocation)
            if (course.officeHours.isNotBlank()) DetailRow("OFFICE HOURS", course.officeHours)

            // The Edit and Delete buttons, side by side.
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onEdit) { Text("Edit Course", color = textColor) }
                OutlinedButton(onClick = { showDeleteDialog = true }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
    // The "Are you sure?" box exists only while showDeleteDialog is true.
    if (showDeleteDialog) {
        DeleteCourseDialog(course.code, onConfirm = onDelete, onDismiss = { showDeleteDialog = false })
    }
}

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

/** Asks "Delete <course code>?" before a course is removed, because a delete cannot be undone. */
@Composable
fun DeleteCourseDialog(courseCode: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val buttonColor = MaterialTheme.colorScheme.onSurface
    // AlertDialog = a small box that pops up over the screen and asks a question.
    AlertDialog(
        // Runs when the student taps outside the box or presses Back.
        onDismissRequest = onDismiss,
        title = { Text("Delete $courseCode?") },
        text = { Text("This removes the course from your phone. It can't be undone.") },
        // Delete runs onConfirm (the course is removed). Cancel runs onDismiss (the box closes).
        confirmButton = { TextButton(onClick = onConfirm) { Text("Delete", color = buttonColor) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel", color = buttonColor) } }
    )
}

// Preview = the picture Android Studio draws next to the code. It uses the first made-up course in SampleCourses.kt.
@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun CourseDetailsScreenPreview() {
    MaterialTheme { CourseDetailsScreen(SampleCourses.all.first(), onEdit = {}, onDelete = {}) }
}
