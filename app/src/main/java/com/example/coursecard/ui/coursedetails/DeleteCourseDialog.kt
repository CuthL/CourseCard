/*
 * FILE: DeleteCourseDialog.kt
 * WHAT: The "Are you sure?" box shown when the student presses Delete on the Course Details screen.
 * PART OF: UI layer (what the student sees): Course Details screen.
 */

package com.example.coursecard.ui.coursedetails

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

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
