/*
 * FILE: build.gradle.kts (top level)
 * WHAT: Settings shared by the whole project. It only names the plugins; app/build.gradle.kts turns them on.
 * PART OF: Build setup (Gradle, the tool that compiles the app).
 */
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
}