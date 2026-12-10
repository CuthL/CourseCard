// The routes that read or change saved courses: the list, Add, Details and Edit.
package com.example.coursecard.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.coursecard.model.Course
import com.example.coursecard.ui.CoursesViewModel
import com.example.coursecard.ui.add.AddCourseScreen
import com.example.coursecard.ui.courses.CoursesScreen
import com.example.coursecard.ui.details.CourseDetailsScreen

/** Tells the NavHost that the "{id}" part of a route like "CourseDetails/3" is a number. */
private val courseIdArgument = listOf(navArgument("id") { type = NavType.IntType })

fun NavGraphBuilder.courseRoutes(
    navController: NavHostController, viewModel: CoursesViewModel, use24HourTime: Boolean
) {
    val goBack: () -> Unit = { navController.popBackStack() }
    // Save writes to the database, then goes back, and the list redraws with the change.
    val save: (Course) -> Unit = {
        viewModel.save(it)
        navController.popBackStack()
    }

    composable(CourseCardScreen.Courses.name) {
        val courses by viewModel.courses.collectAsState()
        CoursesScreen(
            courses = courses,
            onAddCourseClick = { navController.navigate(CourseCardScreen.AddCourse.name) },
            onCourseClick = { course -> navController.navigate("${CourseCardScreen.CourseDetails.name}/${course.id}") },
            use24HourTime = use24HourTime
        )
    }
    composable(CourseCardScreen.AddCourse.name) { AddCourseScreen(onCancel = goBack, onSave = save) }
    // Details and Edit get the course's id from the route and load that course.
    composable("${CourseCardScreen.CourseDetails.name}/{id}", arguments = courseIdArgument) { entry ->
        CourseFromRoute(entry, viewModel) { course ->
            CourseDetailsScreen(
                course = course,
                onEdit = { navController.navigate("${CourseCardScreen.EditCourse.name}/${course.id}") },
                onDelete = {
                    viewModel.delete(course)
                    navController.popBackStack()
                },
                use24HourTime = use24HourTime
            )
        }
    }
    composable("${CourseCardScreen.EditCourse.name}/{id}", arguments = courseIdArgument) { entry ->
        CourseFromRoute(entry, viewModel) { AddCourseScreen(onCancel = goBack, onSave = save, course = it) }
    }
}

/** Loads the course whose id is in this route and shows content(course) once the database has returned it. */
@Composable
private fun CourseFromRoute(
    entry: NavBackStackEntry, viewModel: CoursesViewModel, content: @Composable (Course) -> Unit
) {
    val id = entry.arguments?.getInt("id") ?: 0
    val course by remember(id) { viewModel.course(id) }.collectAsState(initial = null)
    course?.let { content(it) }
}
