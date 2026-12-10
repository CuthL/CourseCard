/*
 * FILE: FormFields.kt
 * WHAT: The two small input pieces the course form uses: a text box with a label (CourseField) and
 *       a button that opens a clock to pick a time (TimeButton).
 * PART OF: UI layer (what the student sees): Add Course and Edit Course screens.
 */

package com.example.coursecard.ui.addcourse

import android.app.TimePickerDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.coursecard.ui.components.toDisplayText
import java.time.LocalTime

/** One single-line text box with a label. onChange runs on every keystroke with the new text. */
@Composable
fun CourseField(label: String, value: String, onChange: (String) -> Unit, modifier: Modifier = Modifier) {
    // OutlinedTextField = a text box with an outline. singleLine = one line only.
    OutlinedTextField(
        value = value, onValueChange = onChange, label = { Text(label) }, singleLine = true, modifier = modifier
    )
}

/** Shows "Start time" until a time is picked, then "Start 4:40 PM". Tapping opens Android's clock dialog. */
@Composable
fun TimeButton(label: String, time: LocalTime?, onPick: (LocalTime) -> Unit, modifier: Modifier = Modifier) {
    // The clock dialog needs the Android context (information about the running app) to open.
    val context = LocalContext.current
    OutlinedButton(
        onClick = {
            // The clock opens on the picked time, or 9:00 AM. false = 12-hour clock with AM and PM.
            val shown = time ?: LocalTime.of(9, 0)
            TimePickerDialog(
                context, { _, hour, minute -> onPick(LocalTime.of(hour, minute)) }, shown.hour, shown.minute, false
            ).show()
        },
        modifier = modifier
    ) {
        val text = if (time == null) "$label time" else "$label ${time.toDisplayText()}"
        Text(text, color = MaterialTheme.colorScheme.onSurface, maxLines = 1)
    }
}
