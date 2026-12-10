/*
 * FILE: TodayClassCard.kt
 * WHAT: The bordered card the Today screen uses for one class: its code, its name (next class only),
 *       the time and the place.
 * PART OF: UI layer (what the student sees): Today screen.
 */

package com.example.coursecard.ui.today

import androidx.compose.foundation.BorderStroke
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
import com.example.coursecard.model.MeetingTime
import com.example.coursecard.ui.components.toDisplayText

/** One class with today's own times. The class name only shows on the next-class card (showName). */
@Composable
fun TodayClassCard(course: Course, meeting: MeetingTime, use24HourTime: Boolean, showName: Boolean) {
    // Example: "4:40 PM – 6:20 PM". The 12- or 24-hour clock follows the Settings screen.
    val time = "${meeting.start.toDisplayText(use24HourTime)} – ${meeting.end.toDisplayText(use24HourTime)}"
    // Card = a box with a border. dp = the unit for sizes on screen, which looks the same on every phone.
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface)
    ) {
        // Column = stack the lines from top to bottom, with a small gap between them.
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.code, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            // The course name is shown only on the "next class" card.
            if (showName) Text(course.name, fontSize = 18.sp)
            Text(time, fontSize = 18.sp)
            Text("Building ${course.building} • Room ${course.room}", fontSize = 18.sp)
        }
    }
}
