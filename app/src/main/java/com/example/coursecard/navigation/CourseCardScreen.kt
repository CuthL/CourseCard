/*
 * FILE: CourseCardScreen.kt
 * WHAT: The list of every screen in the app, and the title each one shows in the top bar.
 *       Each name is also that screen's route (its address) for navigation.
 * PART OF: Navigation (moving between screens).
 */

package com.example.coursecard.navigation

/** Every screen. The name (like Courses) is the route; the text in brackets is the title in the top bar. */
enum class CourseCardScreen(val title: String) {
    Today("CourseCard"),  // The first screen: today's classes.
    Courses("My Courses"),  // The list of saved courses.
    AddCourse("Add Course"),  // The form for a new course.
    CourseDetails("Course Details"),  // Everything about one course.
    EditCourse("Edit Course"),  // The same form, filled in with a saved course.
    Calendar("Calendar"),  // Not built yet: shows "coming soon".
    Settings("Settings")  // Theme and 12- or 24-hour time.
}
