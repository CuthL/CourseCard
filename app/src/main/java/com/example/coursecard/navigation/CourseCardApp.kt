// The whole app: the shared header and bottom bar around whichever screen is showing. MainActivity calls this.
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
import com.example.coursecard.ui.common.ComingSoonScreen
import com.example.coursecard.ui.CoursesViewModel
import com.example.coursecard.ui.settings.SettingsScreen
import com.example.coursecard.ui.today.TodayScreen

/** Like CookieScreen.kt in the Week 10 lesson: the NavHost swaps the screens while the two bars stay. */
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
    // The courses saved on the phone. collectAsState = redraw the screens whenever the database changes.
    val courses by viewModel.courses.collectAsState()
    // The screen showing right now: it sets the header title and which tab is bold.
    // substringBefore("/") turns a route with an id, like "CourseDetails/3", back into "CourseDetails".
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = CourseCardScreen.valueOf(
        (backStackEntry?.destination?.route ?: CourseCardScreen.Today.name).substringBefore("/")
    )
    // Sideways phones are short, so the header and bottom bar get slimmer to leave room.
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        // safeDrawing = stay clear of the status bar, nav bar, and camera cutout.
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            CourseCardTopBar(currentScreen.title, isLandscape) {
                navController.navigate(CourseCardScreen.Settings.name) { launchSingleTop = true }
            }
        },
        bottomBar = { CourseCardBottomBar(currentScreen, isLandscape) { goToTab(navController, it) } }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = CourseCardScreen.Today.name,
            modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)
        ) {
            composable(CourseCardScreen.Today.name) { TodayScreen(courses, use24HourTime = use24HourTime) }
            courseRoutes(navController, viewModel, use24HourTime)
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

/** Switches tabs without stacking up copies of screens, so Back from Courses goes to Today. */
private fun goToTab(navController: NavHostController, screen: CourseCardScreen) {
    navController.navigate(screen.name) {
        popUpTo(CourseCardScreen.Today.name)
        launchSingleTop = true
    }
}
