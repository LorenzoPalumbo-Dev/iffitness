# IFFitness — social fitness app for Android

An Android app that mixes **activity tracking** and a **social network** for sport: record your workouts on a map, set goals, join challenges and share your activities with friends.

Mobile development course project, University of Cagliari (2025). Team project.

## Features

- **Activities on the map**: routes drawn with OpenStreetMap (osmdroid, OSMBonusPack) and device location
- **Statistics**: weekly charts (bar, line and pie) with MPAndroidChart
- **Goals and challenges** per sport (running, walking, swimming, tennis, football, volleyball…)
- **Social feed**: posts with photos and activities, likes, comments, user search
- **Friends and notifications**: friend requests, like/comment notifications
- **Profile**: personal info, my activities, public profiles of other users
- Login and registration flow with favourite sports and personal data

## Tech stack

Kotlin · Android SDK 35 (min SDK 24) · Fragments + ViewPager2 · ViewModel / LiveData · RecyclerView · Material Components · osmdroid · MPAndroidChart · Google Play Services Location

The app runs on sample data kept in memory (`UserManager`, `SportManager`): there is no backend.

## Build

Open the project in Android Studio and run the `app` configuration, or:

```bash
./gradlew assembleDebug
```

## Team

Developed by a team of four students: [@DarkArion03](https://github.com/DarkArion03), [@Dylan704](https://github.com/Dylan704), [@armadillo20](https://github.com/armadillo20) and Lorenzo Palumbo.
