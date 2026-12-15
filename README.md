# CourseCard

An Android app that keeps a college student's classes in one place: what meets today, where it meets, and who teaches it.

Built by Harith and Cuthbert for CSC 438 Mobile Application Development at the College of Staten Island, Fall 2026. Written in Kotlin with Jetpack Compose.

## What the app does

- **Today**: shows your next class and the rest of today's classes, with the building and room. When no class is left today, it lists the next seven days of classes by date.
- **Courses**: one card per course. Tap a card to see everything about it, then edit or delete it.
- **Add Course**: a form for the course code, name, building and room, plus the days it meets (Monday to Saturday). Each day gets its own start and end time, so Monday 9:00 and Wednesday 11:00 can differ. The professor is required. Office hours and office location are optional.
- **Settings**: light, dark or follow-the-phone theme, and 12-hour or 24-hour time.
- **Calendar**: a "coming soon" placeholder for now.

Everything is saved on the phone, so it works without internet and your courses are still there after you close the app.

## Run it on your computer (from nothing)

1. Install **Android Studio** (free, from developer.android.com/studio). If it says this project needs a newer version, use its update link.
2. Install **GitHub Desktop** (free, from desktop.github.com) and sign in.
3. In GitHub Desktop choose File, then Clone repository, pick **CuthL/CourseCard**, and clone it.
4. In Android Studio choose File, then Open, and pick the cloned CourseCard folder. The first time, Android Studio downloads the tools it needs (this needs internet and can take a few minutes). Wait for the progress bar at the bottom to finish.
5. Make a phone to run it on: open Device Manager (the phone icon on the right side), choose Create Device, pick any phone, and pick a system image for Android 10 (API 29) or newer. Or plug in a real Android phone with USB debugging turned on.
6. Press the green Run button at the top. The app opens on the phone.

If something goes wrong, the first thing to try is File, then Sync Project with Gradle Files.

## How the code is organized

Everything lives in `app/src/main/java/com/example/coursecard/`. Every file starts with the same small comment block: `FILE` (its name), `WHAT` (what it does) and `PART OF` (which layer of the app it belongs to), so you can tell what a file is without reading its code.

| Folder | What is inside |
| --- | --- |
| `model` | The two data shapes: a course, and one weekly meeting (a day with its own times). |
| `data` | The database on the phone (Room), the repository the screens ask for courses, and the saved settings. |
| `navigation` | The list of screens, moving between them, and the top and bottom bars. |
| `ui/today`, `ui/courses`, `ui/addcourse`, `ui/coursedetails`, `ui/settings` | One folder per screen. The Add Course form is also used to edit a course. |
| `ui/components`, `ui/theme` | Small pieces shared by several screens (the "coming soon" page and the time text helpers), and the app's colors and text styles. |

How the pieces connect: each screen shows what it is given, one shared ViewModel (`ui/CoursesViewModel.kt`) holds the list of courses, and it reads and writes them through the repository into the Room database.

## Tests

There are two small starter tests that Android Studio created with the project: one runs on the computer (`app/src/test`) and one runs on a phone (`app/src/androidTest`).
