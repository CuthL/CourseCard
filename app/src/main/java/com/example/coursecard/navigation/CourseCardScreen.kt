// The list of screens (routes) and the title each one shows in the header. Calendar is a placeholder.
package com.example.coursecard.navigation

enum class CourseCardScreen(val title: String) {
    Today("CourseCard"),
    Courses("My Courses"),
    AddCourse("Add Course"),
    CourseDetails("Course Details"),
    EditCourse("Edit Course"),
    Calendar("Calendar"),
    Settings("Settings")
}
