/*
 * FILE: CoursesViewModel.kt
 * WHAT: Holds the saved courses for every screen and does Save and Delete. A ViewModel keeps its data
 *       when the phone is rotated, so the list is not reloaded each time. Also builds the ViewModel (the factory).
 * PART OF: UI layer (what the screens show and do).
 */

package com.example.coursecard.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.coursecard.CourseCardApplication
import com.example.coursecard.data.CoursesRepository
import com.example.coursecard.model.Course
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * One ViewModel shared by every screen. It holds the saved courses and does Save and Delete.
 * A ViewModel keeps its data when the phone rotates, so the list is not reloaded every time.
 */
class CoursesViewModel(private val repository: CoursesRepository) : ViewModel() {
    // The saved courses as a StateFlow: a value the screens can watch. It is an empty list until the first load,
    // and keeps running for 5 seconds after the last screen stops watching (for example while the phone rotates).
    val courses: StateFlow<List<Course>> = repository.getAllCourses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    /** A live view of one course, found by its id. */
    fun course(id: Int) = repository.getCourse(id)

    /** A new course (id 0) is added; a course that already has an id is updated. */
    fun save(course: Course) {
        // viewModelScope.launch runs the work in the background and cancels it if the ViewModel is cleared.
        viewModelScope.launch {
            if (course.id == 0) repository.insertCourse(course) else repository.updateCourse(course)
        }
    }

    /** Removes a course. */
    fun delete(course: Course) {
        viewModelScope.launch { repository.deleteCourse(course) }
    }
}

/**
 * Builds the CoursesViewModel and gives it the repository from the app's container.
 * Android needs a factory like this whenever a ViewModel takes something in its constructor.
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        // This runs when a screen first asks for the ViewModel.
        initializer {
            // Find our Application object, which holds the container.
            val app = this[APPLICATION_KEY] as CourseCardApplication
            CoursesViewModel(app.container.coursesRepository)
        }
    }
}
