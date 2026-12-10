package com.example.coursecard.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.coursecard.model.Course
import kotlinx.coroutines.flow.Flow

/**
 * The questions the app can ask the courses table.
 * Flow = a live list: the screens update by themselves whenever a course is added, changed or deleted.
 * suspend = runs off the main thread, so a slow save never freezes the screen.
 */
@Dao
interface CourseDao {
    @Query("SELECT * FROM courses ORDER BY code")
    fun getAll(): Flow<List<Course>>

    @Query("SELECT * FROM courses WHERE id = :id")
    fun get(id: Int): Flow<Course?>

    @Insert
    suspend fun insert(course: Course)

    @Update
    suspend fun update(course: Course)

    @Delete
    suspend fun delete(course: Course)
}
