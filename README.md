# CampusMate

CampusMate is an Android app that helps university students keep track of their assignments and class attendance in one place. It was built in Android Studio (Java + XML) for the **Open Ended Android App Development Lab**.

## Problem

Students juggle assignments from several subjects with different due dates and priorities, and they often don't know where their attendance stands until it's too late. CampusMate puts tasks, attendance per subject and a student profile on one dashboard, and keeps everything stored on the phone so it works offline.

## Features

- **Dashboard**: welcome message with the student's name and avatar initial, plus live counts of total, completed and pending tasks and overall attendance percentage.
- **Add assignment**: form with title, subject, description, due date (date picker dialog) and priority (Low / Medium / High spinner), with input validation.
- **Task list**: all assignments in a RecyclerView; mark one as completed or delete it, each behind a confirmation dialog.
- **Attendance tracker**: add subjects through a dialog, mark each class present or absent, and see the percentage per subject and overall.
- **Student profile**: name, registration number, email, university, department and semester, saved and cleared with SharedPreferences.
- **Dark mode**: Material 3 DayNight theme with a separate night theme.

## Screens (Activities)

| Activity | Purpose |
|---|---|
| `MainActivity` | Dashboard and navigation hub (launcher) |
| `AddTaskActivity` | Create a new assignment |
| `TaskListActivity` | View, complete and delete assignments |
| `AttendanceActivity` | Add subjects and mark attendance |
| `ProfileActivity` | Save the student profile |

Navigation between screens uses explicit `Intent`s.

## Architecture

A simple activity-based structure:

- **UI**: Activities with XML layouts (`res/layout`), RecyclerView adapters `TaskAdapter` and `AttendanceAdapter`.
- **Models**: `Task` and `Attendance`.
- **Data**: `DatabaseHelper` (SQLiteOpenHelper) for tasks and attendance; SharedPreferences (`CampusMateProfile`) for the profile.

### Database

SQLite database `CampusMate.db` (version 2) with two tables:

- `tasks`: `id`, `title`, `subject`, `description`, `due_date`, `priority`, `status` (default `Pending`)
- `attendance`: `id`, `subject` (unique), `total_classes`, `present_classes`, `absent_classes`

## Lab requirements checklist

| Requirement | Where it's met |
|---|---|
| Minimum 3 activities | 5 activities |
| Navigation using Intents | Dashboard buttons in `MainActivity` |
| Data storage | SQLite (`DatabaseHelper`) + SharedPreferences (profile) |
| List display (RecyclerView) | Task list and attendance list |
| Forms, buttons, dialogs | Add-task form, DatePickerDialog, AlertDialogs for add subject / complete / delete |
| Advanced feature | Not implemented yet: `NotificationHelper` is an empty placeholder (planned: due-date reminder notifications) |
| Bonus: Dark mode | Material 3 DayNight theme |
| Bonus: Material You UI | Material 3 components |

## Tech stack

- Language: Java 11
- UI: XML layouts, Material Components 3
- Min SDK 24, target/compile SDK 36
- Android Gradle Plugin 9.1.1

## Build and run

1. Clone the repo and open the folder in Android Studio.
2. Let Gradle sync (Android Studio creates `local.properties` with your SDK path).
3. Run the `app` configuration on an emulator or device (Android 7.0+).

To build a debug APK from the command line:

```
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Future improvements

- Due-date reminder notifications (finish `NotificationHelper`)
- Edit existing assignments
- Sort and filter tasks by due date, subject or priority
- Cloud backup with Firebase
