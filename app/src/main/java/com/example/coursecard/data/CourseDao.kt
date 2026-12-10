/*
 * FILE: CourseDao.kt
 * WHAT: The list of things the app can do with the saved courses: get all, get one, add, change, delete.
 *       Only the function names and the SQL are written here; Room writes the code that runs them.
 * PART OF: Data layer (saving and loading data).
 */

package com.example.coursecard.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.coursecard.model.Course
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object): everything the app can ask of the "courses" table.
 * Flow = a live list: screens update by themselves whenever a course is added, changed or deleted.
 * suspend = runs in the background, so a slow save never freezes the screen.
 */
@Dao
interface CourseDao {
    // All courses, sorted by course code (A to Z).
    @Query("SELECT * FROM courses ORDER BY code")
    fun getAll(): Flow<List<Course>>

    // One course, found by its id. The value is null if no course has that id.
    @Query("SELECT * FROM courses WHERE id = :id")
    fun get(id: Int): Flow<Course?>

    // Add a new course.
    @Insert
    suspend fun insert(course: Course)

    // Save changes to a course that already exists (Room finds it by its id).
    @Update
    suspend fun update(course: Course)

    // Remove a course.
    @Delete
    suspend fun delete(course: Course)
}
