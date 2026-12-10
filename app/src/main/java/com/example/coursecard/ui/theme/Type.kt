/*
 * FILE: Type.kt
 * WHAT: The app's text styles (font, size, line height, spacing). Only the body text style is set here;
 *       every other style uses the Material 3 default.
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