/*
 * FILE: CoursesRepository.kt
 * WHAT: The go-between for the screens and the database. CoursesRepository lists what the screens may ask for;
 *       OfflineCoursesRepository does the work using the phone's own database.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import com.example.coursecard.model.Course
import kotlinx.coroutines.flow.Flow

/** What the screens may ask for. Screens use this list of functions and never touch the database directly. */
interface CoursesRepository {
    // A live list of every saved course.
    fun getAllCourses(): Flow<List<Course>>
    // A live view of one course, found by its id (null if there is none).
    fun getCourse(id: Int): Flow<Course?>
    // Add, change and delete are suspend: they run in the background so the screen never freezes.
    suspend fun insertCourse(course: Course)
    suspend fun updateCourse(course: Course)
    suspend fun deleteCourse(course: Course)
}

/** The real version: every read and write goes to the database on the phone, so it works without internet. */
class OfflineCoursesRepository(private val dao: CourseDao) : CoursesRepository {
    // Each function passes the request on to the DAO.
    override fun getAllCourses() = dao.getAll()
    override fun getCourse(id: Int) = dao.get(id)
    override suspend fun insertCourse(course: Course) = dao.insert(course)
    override suspend fun updateCourse(course: Course) = dao.update(course)
    override suspend fun deleteCourse(course: Course) = dao.delete(course)
}
