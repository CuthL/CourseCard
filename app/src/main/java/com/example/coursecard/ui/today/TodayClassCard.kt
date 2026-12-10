// The bordered card Today uses for one class: code, optional name, time and location.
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
import com.example.coursecard.ui.common.toDisplayText

/** One class with today's own times. The class name only shows on the next-class card (showName). */
@Composable
fun TodayClassCard(course: Course, meeting: MeetingTime, use24HourTime: Boolean, showName: Boolean) {
    val time = "${meeting.start.toDisplayText(use24HourTime)} – ${meeting.end.toDisplayText(use24HourTime)}"
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.code, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            if (showName) Text(course.name, fontSize = 18.sp)
            Text(time, fontSize = 18.sp)
            Text("Building ${course.building} • Room ${course.room}", fontSize = 18.sp)
        }
    }
}
