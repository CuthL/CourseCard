/*
 * FILE: CourseRoutes.kt
 * WHAT: The routes that work with saved courses: the list, Add, Details and Edit. Each route connects
 *       a route name to a screen and says what happens when that screen's buttons are pressed.
 * PART OF: Navigation (moving between screens).
 */

package com.example.coursecard.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.coursecard.model.Course
import com.example.coursecard.ui.CoursesViewModel
import com.example.coursecard.ui.addcourse.AddCourseScreen
import com.example.coursecard.ui.courses.CoursesScreen
import com.example.coursecard.ui.coursedetails.CourseDetailsScreen

/** Tells the NavHost that the "{id}" part of a route like "CourseDetails/3" is a number. */
private val courseIdArgument = listOf(navArgument("id") { type = NavType.IntType })

/** Adds the four course routes (list, add, details, edit) to the app's NavHost. */
fun NavGraphBuilder.courseRoutes(
    navController: NavHostController, viewModel: CoursesViewModel, use24HourTime: Boolean
) {
    // True only while the current screen is fully on top. A fast second tap finds the screen already leaving,
    // so it is ignored instead of going back a second time.
    val isOnTop = { navController.currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED }
    // Cancel and Back both return to the previous screen.
    val goBack: () -> Unit = { if (isOnTop()) navController.popBackStack() }
    // Save: write the course to the database, then go back. The list redraws with the change.
    val save: (Course) -> Unit = {
        if (isOnTop()) {
            viewModel.save(it)
            navController.popBackStack()
        }
    }

    // The list of courses. Its buttons open the Add form or one course's details.
    composable(CourseCardScreen.Courses.name) {
        val courses by viewModel.courses.collectAsState()
        CoursesScreen(
            courses = courses,
            onAddCourseClick = { navController.navigate(CourseCardScreen.AddCourse.name) },
            onCourseClick = { course -> navController.navigate("${CourseCardScreen.CourseDetails.name}/${course.id}") },
            use24HourTime = use24HourTime
        )
    }
    // A new course: the form starts empty.
    composable(CourseCardScreen.AddCourse.name) {
        AddCourseScreen(onCancel = goBack, onSave = save, use24HourTime = use24HourTime)
    }
    // Details: the route carries the course's id (for example "CourseDetails/3"), and that course is loaded.
    composable("${CourseCardScreen.CourseDetails.name}/{id}", arguments = courseIdArgument) { entry ->
        CourseFromRoute(entry, viewModel) { course ->
            CourseDetailsScreen(
                course = course,
                onEdit = { navController.navigate("${CourseCardScreen.EditCourse.name}/${course.id}") },
                onDelete = {
                    if (isOnTop()) {
                        viewModel.delete(course)
                        navController.popBackStack()
                    }
                },
                use24HourTime = use24HourTime
            )
        }
    }
    // Edit: the same form as Add, filled in with the saved course.
    composable("${CourseCardScreen.EditCourse.name}/{id}", arguments = courseIdArgument) { entry ->
        CourseFromRoute(entry, viewModel) {
            AddCourseScreen(onCancel = goBack, onSave = save, use24HourTime = use24HourTime, course = it)
        }
    }
}

/** Loads the course whose id is in this route and shows content(course) once the database has returned it. */
@Composable
private fun CourseFromRoute(
    entry: NavBackStackEntry, viewModel: CoursesViewModel, content: @Composable (Course) -> Unit
) {
    // The id from the route, for example 3 in "CourseDetails/3".
    val id = entry.arguments?.getInt("id") ?: 0
    // Starts as null. remember(id) loads again only when the id changes.
    val course by remember(id) { viewModel.course(id) }.collectAsState(initial = null)
    // Show the screen only once the course has loaded.
    course?.let { content(it) }
}
