// One weekly meeting of a course: a day plus that day's own start and end time.
package com.example.coursecard.model

import java.time.DayOfWeek
import java.time.LocalTime

/** A course has one of these for each day it meets, so Monday and Wednesday can have different times. */
data class MeetingTime(val day: DayOfWeek, val start: LocalTime, val end: LocalTime)
