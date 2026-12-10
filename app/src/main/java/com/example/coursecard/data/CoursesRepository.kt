package com.example.coursecard.data

import com.example.coursecard.model.Course
import kotlinx.coroutines.flow.Flow

/** What the screens may ask for. They never talk to the database directly (same idea as Week 12). */
interface CoursesRepository {
    fun getAllCourses(): Flow<List<Course>>
    fun getCourse(id: Int): Flow<Course?>
    suspend fun insertCourse(course: Course)
    suspend fun updateCourse(course: Course)
    suspend fun deleteCourse(course: Course)
}

/** The real answer: everything comes from and goes to the phone's own database, so it works offline. */
class OfflineCoursesRepository(private val dao: CourseDao) : CoursesRepository {
    override fun getAllCourses() = dao.getAll()
    override fun getCourse(id: Int) = dao.get(id)
    override suspend fun insertCourse(course: Course) = dao.insert(course)
    override suspend fun updateCourse(course: Course) = dao.update(course)
    override suspend fun deleteCourse(course: Course) = dao.delete(course)
}
