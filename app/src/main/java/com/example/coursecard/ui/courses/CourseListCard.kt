// One course on the My Courses list. Tap it to open the course's details.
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
import com.example.coursecard.ui.common.scheduleLines

/** A bordered card: code, name, then a "M/W • 4:40 – 6:20 PM" line for each group of days with the same time. */
@Composable
fun CourseListCard(course: Course, use24HourTime: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.code, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            Text(course.name, fontSize = 18.sp)
            scheduleLines(course.meetings, use24HourTime).forEach { Text(it, fontSize = 18.sp) }
        }
    }
}
