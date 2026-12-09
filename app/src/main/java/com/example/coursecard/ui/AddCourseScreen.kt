package com.example.coursecard.ui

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/** Frame 2.1: the Add Course form: a box for each course detail, plus Cancel and Save. */
@Composable
fun AddCourseScreen(onCancel: () -> Unit, modifier: Modifier = Modifier) {
    // What the student has typed so far. remember = keep it when the screen redraws.
    var code by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var building by remember { mutableStateOf("") }
    var room by remember { mutableStateOf("") }
    var professorName by remember { mutableStateOf("") }
    var officeHours by remember { mutableStateOf("") }
    var officeLocation by remember { mutableStateOf("") }
    // Save works only once the required boxes have text. Office hours and location are optional.
    val canSave = listOf(code, name, building, room, professorName).all { it.isNotBlank() }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            // verticalScroll: the form scrolls when it is taller than the screen, like a sideways phone.
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CourseField("Course code", code, { code = it }, Modifier.fillMaxWidth())
            CourseField("Course name", name, { name = it }, Modifier.fillMaxWidth())

            // Building and Room sit side by side; weight(1f) = each takes half the width.
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CourseField("Building", building, { building = it }, Modifier.weight(1f))
                CourseField("Room", room, { room = it }, Modifier.weight(1f))
            }

            CourseField("Professor", professorName, { professorName = it }, Modifier.fillMaxWidth())
            CourseField("Office hours (optional)", officeHours, { officeHours = it }, Modifier.fillMaxWidth())
            CourseField("Office location (optional)", officeLocation, { officeLocation = it }, Modifier.fillMaxWidth())

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onCancel) { Text("Cancel", color = MaterialTheme.colorScheme.onSurface) }
                Button(
                    onClick = { /* TODO: save the course. */ },
                    enabled = canSave,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onSurface)
                ) { Text("Save") }
            }
        }
    }
}

/** One single-line text box with a label. onChange runs on every keystroke with the new text. */
@Composable
private fun CourseField(label: String, value: String, onChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        modifier = modifier
    )
}

@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun AddCourseScreenPreview() {
    MaterialTheme {
        AddCourseScreen(onCancel = {})
    }
}
