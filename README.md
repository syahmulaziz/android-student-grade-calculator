# Android Student Grade Calculator

A native Android application developed using **Kotlin and XML layouts**. The application calculates students' total marks, average marks, and final grades while demonstrating Android development fundamentals, input validation, lifecycle management, and automated unit testing.

## Features

- Enter a student's name and marks for Mathematics, English, and Science.
- Calculate total marks and average marks.
- Assign grades A, B, C, or F based on the average.
- Validate empty inputs and marks outside the 0–100 range.
- Display average marks to two decimal places.
- Support scrolling when the on-screen keyboard is open.
- Preserve the calculated result during Activity recreation.
- Use Android string, color, and drawable resources.
- Verify grading logic through automated unit tests.

## Application Screenshot

![Student Grade Calculator](screenshots/calculator-result.png)

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Application logic |
| Android SDK | Android application development |
| XML | User interface layouts |
| Android Studio | Development environment |
| Gradle (Kotlin DSL) | Build automation |
| JUnit | Automated unit testing |

## Grading System

| Average Marks | Grade |
|---|---|
| 80–100 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| Below 60 | F |

## Project Structure

- `MainActivity.kt` — Handles user interaction, input validation, UI updates, and lifecycle state restoration.
- `GradeCalculator.kt` — Contains the grading logic.
- `GradeCalculatorTest.kt` — Contains automated tests for grade categories and boundaries.
- `res/layout/` — Defines the application's XML user interface.
- `res/drawable/` — Contains custom drawable resources.
- `res/values/` — Contains string, color, and theme resources.

## Installation and Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/syahmulaziz/android-student-grade-calculator.git
   ```

2. Open the cloned project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Install the required Android SDK components if prompted.
5. Select a compatible Android emulator or connected Android device.
6. Run the `app` configuration.

## Running Unit Tests

Run the local unit tests using the Gradle wrapper.

On Windows:

```powershell
.\gradlew.bat testDebugUnitTest
```

On macOS or Linux:

```bash
./gradlew testDebugUnitTest
```

The project includes 10 grading tests covering typical grade values and grade boundaries.

## Testing

The application was manually tested for:

- Successful project build.
- Correct grade calculations.
- Empty and invalid input handling.
- Minimum and maximum valid marks.
- Activity state restoration after rotation.
- Scrolling while the Android keyboard is visible.

**Final verification:** 10 automated unit tests passed, and all six final QA checks passed.

## Learning Outcomes

This project demonstrates practical experience with:

- Kotlin programming fundamentals.
- Android XML layouts and resources.
- Event-driven programming with click listeners.
- Null safety and input validation.
- Activity lifecycle callbacks.
- Saving and restoring temporary UI state.
- Responsive Android layouts and window insets.
- Unit testing with JUnit.

## Future Improvements

- Introduce ViewModel for improved separation of UI and business logic.
- Add persistent storage for student records.
- Support additional subjects.
- Improve UI styling and accessibility.
- Add instrumented UI tests.

## Project Status

**Version 1.0 — Completed learning project.**

Developed as part of a hands-on Android development learning journey.