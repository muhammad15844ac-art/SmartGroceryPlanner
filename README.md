# Smart Grocery Planner (Android / Java)

A front-end-only Android assignment project using Java, XML, AndroidX, Material Components and RecyclerView.

## Features
- Bottom navigation: Grocery, Meal Planner, Favorites, Profile
- Grocery category cards with tappable sample item lists
- Add grocery item dialog
- Sort action (A–Z)
- Settings popup
- Weekly meal cards (Monday–Sunday)
- Favorites and profile screens

## Important assignment note
This project intentionally has **no backend**. Grocery data is sample/in-memory data and resets when the app process is restarted. No SQLite or Firebase is used.

## Open/build
Open this folder in Android Studio if available, or use a cloud Android build environment with JDK 17, Android SDK platform 35, and Gradle 8.9 or compatible.

Build command:
```bash
gradle assembleDebug
```
APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Browser demo
A native Android Java/XML app cannot run directly as a normal website. Build the APK first, then upload the APK to a browser-based Android emulator service (for example Appetize) if your account/plan supports it.
