/*
 * FILE: AddCourseScreen.kt
 * WHAT: The form for adding a course, or for editing a saved one: a box for each course detail,
 *       plus Cancel and Save.
 * PART OF: UI layer (what the student sees): Add Course and Edit Course screens.
 */

package com.example.coursecard.ui.addcourse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coursecard.model.Course
import com.example.coursecard.ui.theme.AppText

/**
 * The course form. Pass a course to edit it (the boxes start filled in), or null to add a new one
 * (the boxes start empty). onCancel goes back without saving. onSave receives the finished Course.
 * use24HourTime makes the time buttons and the clock show 24-hour time instead of AM and PM.
 */
@Composable
fun AddCourseScreen(
    onCancel: () -> Unit, onSave: (Course) -> Unit, modifier: Modifier = Modifier, course: Course? = null,
    use24HourTime: Boolean = false
) {
    // What the student has typed or picked so far. remember = keep the value while the screen redraws;
    // rememberSaveable also keeps it when the phone is rotated.
    var code by rememberSaveable { mutableStateOf(course?.code ?: "") }
    var name by rememberSaveable { mutableStateOf(course?.name ?: "") }
    // The chosen days, each with a start and an end time (see MeetingTimesField.kt).
    var times by rememberSaveable { mutableStateOf(course?.meetings.toTimesByDay()) }
    var building by rememberSaveable { mutableStateOf(course?.building ?: "") }
    var room by rememberSaveable { mutableStateOf(course?.room ?: "") }
    var professorName by rememberSaveable { mutableStateOf(course?.professorName ?: "") }
    var officeHours by rememberSaveable { mutableStateOf(course?.officeHours ?: "") }
    var officeLocation by rememberSaveable { mutableStateOf(course?.officeLocation ?: "") }
    // The meetings to save. It stays null until at least one day is chosen, every chosen day has both
    // a start and an end time, and each end is after its start.
    val meetings = times.toMeetings()
    // Save works only once everything required is filled in. Office hours and location are optional.
    val canSave = listOf(code, name, building, room, professorName).all { it.isNotBlank() } && meetings != null

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            // verticalScroll: the form scrolls when it is taller than the screen, like a sideways phone.
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CourseField("Course code", code, { code = it }, Modifier.fillMaxWidth())
            CourseField("Course name", name, { name = it }, Modifier.fillMaxWidth())
            MeetingTimesField(times, use24HourTime) { times = it }

            // Building and Room sit side by side; weight(1f) = each takes half the width.
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CourseField("Building", building, { building = it }, Modifier.weight(1f))
                CourseField("Room", room, { room = it }, Modifier.weight(1f))
            }
            CourseField("Professor", professorName, { professorName = it }, Modifier.fillMaxWidth())
            CourseField("Office hours (optional)", officeHours, { officeHours = it }, Modifier.fillMaxWidth())
            CourseField("Office location (optional)", officeLocation, { officeLocation = it }, Modifier.fillMaxWidth())

            // Tells the student why Save is grayed out. It disappears once the form is complete.
            if (!canSave) {
                Text(
                    "Save turns on once every box without \"(optional)\" is filled in " +
                        "and at least one day has a start and a later end time.",
                    style = AppText.small, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // The two buttons at the bottom. Save stays grayed out until canSave is true.
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onCancel) { Text("Cancel", color = MaterialTheme.colorScheme.onSurface) }
                Button(
                    // id 0 = a new course (the database picks its id); an edited course keeps its own id.
                    onClick = {
                        onSave(
                            // Build the Course from the boxes. trim() removes extra spaces at the start and end.
                            // meetings!! is safe here: Save is only enabled when meetings is not null.
                            Course(
                                id = course?.id ?: 0, code = code.trim(), name = name.trim(), meetings = meetings!!,
                                building = building.trim(), room = room.trim(), professorName = professorName.trim(),
                                officeHours = officeHours.trim(), officeLocation = officeLocation.trim()
                            )
                        )
                    },
                    enabled = canSave,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onSurface)
                ) { Text("Save") }
            }
        }
    }
}

// Preview = the picture Android Studio draws next to the code.
@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun AddCourseScreenPreview() {
    MaterialTheme { AddCourseScreen(onCancel = {}, onSave = {}) }
}
