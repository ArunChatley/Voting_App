# Voting_App

Voting_App is a legacy Android app (Java) for voting-related workflows, built as a portfolio project. The codebase includes splash, login, and registration screens, home and bottom-navigation screens, a form-submission screen, and a voting-card screen, with Firebase Messaging and Google Maps dependencies declared in the build file.

## Features (from the code)

- Splash, login, and registration screens
- Home and bottom-navigation screens
- Form-submission screen
- Voting-card screen
- Firebase Messaging and Google Maps libraries declared in `app/build.gradle`

## Tech stack

- Java, Android SDK (compile/target SDK 29, min SDK 16)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout)
- Volley for networking, Glide for image loading
- Firebase Messaging, Google Play Services Maps and Location
- Package: `com.ritesh.votingapp`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend services referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
