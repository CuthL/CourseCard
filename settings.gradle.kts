/*
 * FILE: settings.gradle.kts
 * WHAT: Tells Gradle where to download tools and libraries from, and that the project has one module, ":app"
 *       (the Android app itself).
 * PART OF: Build setup (Gradle, the tool that compiles the app).
 */

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CourseCard"
include(":app")
 