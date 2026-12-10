/*
 * FILE: CourseCardApp.kt
 * WHAT: The frame around every screen. The top bar and bottom bar stay in place while a NavHost
 *       swaps the screen in the middle. It also says which screen opens for each route.
 * PART OF: Navigation (moving between screens).
 */

package com.example.coursecard.navigation

import android.content.res.Configuration
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.coursecard.data.ThemePreference
import com.example.coursecard.ui.AppViewModelProvider
import com.example.coursecard.ui.components.ComingSoonScreen
import com.example.coursecard.ui.CoursesViewModel
import com.example.coursecard.ui.settings.SettingsScreen
import com.example.coursecard.ui.today.TodayScreen

/**
 * The whole app. MainActivity calls this.
 * A route is a screen's address, like "Courses". Navigating to a route shows that screen.
 * The settings values come from MainActivity and are passed down to the screens that use them.
 */
@Composable
fun CourseCardApp(
    navController: NavHostController = rememberNavController(),
    viewModel: CoursesViewModel = viewModel(factory = AppViewModelProvider.Factory),
    themePreference: ThemePreference = ThemePreference.System,
    use24HourTime: Boolean = false,
    onThemeChange: (ThemePreference) -> Unit = {},
    onTimeFormatChange: (Boolean) -> Unit = {},
    appVersion: String = "1.0"
) {
    // The saved courses. collectAsState = redraw the screens whenever the saved list changes.
    val courses by viewModel.courses.collectAsState()
    // Which screen is showing right now. It decides the top bar title and which tab is bold.
    // Some routes carry a course id, like "CourseDetails/3"; substringBefore("/") keeps just "CourseDetails".
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = CourseCardScreen.valueOf(
        (backStackEntry?.destination?.route ?: CourseCardScreen.Today.name).substringBefore("/")
    )
    // A phone turned sideways (landscape) is short, so the two bars get slimmer to leave room for the screen.
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Scaffold = the basic page layout: a top bar, a bottom bar, and the screen in the middle.
    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        // safeDrawing = keep content clear of the status bar, the navigation bar and any camera cutout.
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            CourseCardTopBar(currentScreen.title, isLandscape) {
                navController.navigate(CourseCardScreen.Settings.name) { launchSingleTop = true }
            }
        },
        bottomBar = { CourseCardBottomBar(currentScreen, isLandscape) { goToTab(navController, it) } }
    ) { innerPadding ->
        // NavHost shows the screen that matches the current route. startDestination is the first screen (Today).
        NavHost(
            navController = navController,
            startDestination = CourseCardScreen.Today.name,
            modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)
        ) {
            // Each composable(...) line connects one route to the screen it shows.
            composable(CourseCardScreen.Today.name) { TodayScreen(courses, use24HourTime = use24HourTime) }
            // The course routes (list, add, details, edit) are in CourseRoutes.kt.
            courseRoutes(navController, viewModel, use24HourTime)
            // Calendar is not built yet, so it shows a "coming soon" page.
            composable(CourseCardScreen.Calendar.name) { ComingSoonScreen("Calendar") }
            composable(CourseCardScreen.Settings.name) {
                SettingsScreen(
                    themePreference = themePreference,
                    use24HourTime = use24HourTime,
                    onThemeChange = onThemeChange,
                    onTimeFormatChange = onTimeFormatChange,
                    appVersion = appVersion
                )
            }
        }
    }
}

/** Opens a tab without stacking copies of screens, so pressing Back from Courses returns to Today. */
private fun goToTab(navController: NavHostController, screen: CourseCardScreen) {
    navController.navigate(screen.name) {
        // popUpTo = first remove the screens above Today. launchSingleTop = never open a second copy of a screen.
        popUpTo(CourseCardScreen.Today.name)
        launchSingleTop = true
    }
}
