// Two small pieces of the Details screen: a labeled value, and the "Are you sure?" box for Delete.
package com.example.coursecard.ui.details

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** A small gray label with the value under it, like "LOCATION" over "Building 1N • Room 115". */
@Composable
fun DetailRow(label: String, value: String) {
    Column {
        val grayText = MaterialTheme.colorScheme.onSurfaceVariant
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = grayText)
        Text(value, fontSize = 18.sp)
    }
}

/** Asks before a course is deleted, since it can't be undone. */
@Composable
fun DeleteCourseDialog(courseCode: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val buttonColor = MaterialTheme.colorScheme.onSurface
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete $courseCode?") },
        text = { Text("This removes the course from your phone. It can't be undone.") },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Delete", color = buttonColor) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel", color = buttonColor) } }
    )
}
