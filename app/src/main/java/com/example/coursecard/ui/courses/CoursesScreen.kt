/*
 * FILE: CoursesScreen.kt
 * WHAT: The My Courses screen: the term, one card for each saved course, and a "+ ADD COURSE" button.
 * PART OF: UI layer (what the student sees): My Courses screen.
 */

package com.example.coursecard.ui.courses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursecard.data.SampleCourses
import com.example.coursecard.model.Course
import com.example.coursecard.ui.theme.AppText

/**
 * The My Courses screen: "Fall 2026", one card for each course, then "+ ADD COURSE".
 * It is a scrolling grid: one column when the phone is upright, and cards side by side when the phone
 * is sideways, so landscape does not feel cramped.
 * onAddCourseClick opens the Add Course form. onCourseClick opens one course's details.
 */
@Composable
fun CoursesScreen(
    courses: List<Course>,
    onAddCourseClick: () -> Unit,
    onCourseClick: (Course) -> Unit,
    use24HourTime: Boolean = false
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        // LazyVerticalGrid only draws the cards that are on screen. Adaptive = as many columns as fit,
        // each at least 280 dp wide.
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 280.dp),
            modifier = Modifier.padding(horizontal = 24.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // The term is typed in for now. Later it could come from the CSI academic calendar.
            // maxLineSpan = this item is as wide as the whole grid, so it sits alone on its row.
            item(span = { GridItemSpan(maxLineSpan) }) { Text("Fall 2026", style = AppText.body) }

            // Nothing saved yet: tell the student what to do instead of showing a blank screen.
            if (courses.isEmpty()) item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    "No courses yet. Tap + ADD COURSE to add one.",
                    style = AppText.body, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // One card for each saved course.
            items(courses) { course -> CourseListCard(course, use24HourTime, onClick = { onCourseClick(course) }) }

            item(span = { GridItemSpan(maxLineSpan) }) {
                // Grids stretch items to full width; this keeps the button on the left.
                TextButton(onClick = onAddCourseClick, modifier = Modifier.wrapContentWidth(Alignment.Start)) {
                    Text("+ ADD COURSE", color = MaterialTheme.colorScheme.onSurface, fontSize = 16.sp)
                }
            }
        }
    }
}

// Preview = the picture Android Studio draws next to the code. It uses the made-up courses in SampleCourses.kt.
@Preview(showBackground = true, widthDp = 393, heightDp = 851)
@Composable
private fun CoursesScreenPreview() {
    MaterialTheme { CoursesScreen(SampleCourses.all, onAddCourseClick = {}, onCourseClick = {}) }
}
