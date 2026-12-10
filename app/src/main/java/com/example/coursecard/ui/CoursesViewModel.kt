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
 * One ViewModel shared by every screen: it holds the saved courses and does Save and Delete.
 * A ViewModel survives rotating the phone (Week 9), so the list is not reloaded every time.
 */
class CoursesViewModel(private val repository: CoursesRepository) : ViewModel() {
    // stateIn: turns the database's live list into state the screens can read. Empty until the first load.
    val courses: StateFlow<List<Course>> = repository.getAllCourses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun course(id: Int) = repository.getCourse(id)

    /** A new course (id 0) is added; a course that already has an id is updated. */
    fun save(course: Course) {
        viewModelScope.launch {
            if (course.id == 0) repository.insertCourse(course) else repository.updateCourse(course)
        }
    }

    fun delete(course: Course) {
        viewModelScope.launch { repository.deleteCourse(course) }
    }
}

/** Builds the ViewModel and gives it the repository from the app's container. */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val app = this[APPLICATION_KEY] as CourseCardApplication
            CoursesViewModel(app.container.coursesRepository)
        }
    }
}
