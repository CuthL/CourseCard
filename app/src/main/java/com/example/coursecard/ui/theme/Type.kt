/*
 * FILE: Type.kt
 * WHAT: The app's text styles (font, size, line height, spacing). The body text style is set in Typography and
 *       every other Material 3 style uses its default. AppText holds the sizes the screens pick directly,
 *       so changing a number there changes that text on every screen that uses it.
 * PART OF: UI layer (what the student sees): theme (colors and text styles).
 */

package com.example.coursecard.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Typography = the set of text styles every screen can use, such as titleLarge and bodyLarge.
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)

// The sizes the screens use, from largest to smallest. They follow the Material 3 sizes (24, 20, 16 and 14).
object AppText {
    // The title of a screen in the top bar, such as "Today" or "My Courses".
    val screenTitle = TextStyle(
        fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = 0.5.sp, fontWeight = FontWeight.Medium
    )

    // A page heading or a course code, such as "Today's Schedule" or "CSC 438".
    val heading = TextStyle(fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.Medium)

    // Plain text, such as the lines on a class card.
    val body = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp)

    // A small bold label above a group, such as "NEXT CLASS".
    val label = TextStyle(
        fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.5.sp, fontWeight = FontWeight.SemiBold
    )

    // Small helper text, such as the hint under the meeting times.
    val small = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp)
}