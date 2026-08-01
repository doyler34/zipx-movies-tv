# Zipx Movies

A native Amazon Fire TV / Android TV streaming app, built with Kotlin and Jetpack Compose for TV.

This repository currently contains a starter scaffold: a dark home screen with the
"Zipx Movies" title and one focusable "Browse Movies" button, wired up for D-pad
and Firestick remote navigation. No movie browsing/playback features are implemented yet.

## Tech stack

- Kotlin
- Jetpack Compose + [Compose for TV](https://developer.android.com/jetpack/androidx/releases/tv) (`androidx.tv:tv-material`, `androidx.tv:tv-foundation`)
- [Media3 / ExoPlayer](https://developer.android.com/media/media3/exoplayer) (dependency wired in for upcoming playback work)
- Android WebView support (`INTERNET` permission declared, ready for embedded web content)
- Gradle Kotlin DSL, with dependency versions managed in `gradle/libs.versions.toml`

## Project configuration

- Package / application ID: `com.zipx.movies.tv`
- Minimum SDK: 23
- Target/compile SDK: 35 (Android 15)
- Landscape-only, TV launcher (Leanback) support, no touchscreen required
- D-pad / remote navigation only — no touch-specific UI

## Project structure

```
app/src/main/java/com/zipx/movies/tv/
├── ZipxApplication.kt        # Application entry point
├── MainActivity.kt           # Single activity, hosts Compose content + remote key logging
├── input/
│   └── RemoteKeyHandler.kt   # Recognises/logs D-pad, play/pause, rewind, FF, back key events
└── ui/
    ├── HomeScreen.kt         # Dark home screen: title + focusable "Browse Movies" button
    └── theme/
        ├── Color.kt
        └── Theme.kt
```

## Remote control support

- Full D-pad navigation (up/down/left/right/center) via standard Compose focus handling.
- The "Browse Movies" button requests focus on launch and shows a visible highlight border
  when focused, so D-pad center / Enter can select it immediately.
- `MainActivity` logs D-pad, play/pause, rewind, fast-forward, and back key events
  (tag `ZipxRemoteInput`) as a foundation for wiring up real playback controls later.

## Building

Open the project in Android Studio (Ladybug or newer) and run it on an Android TV
emulator, a Fire TV device, or an Android TV device. Alternatively, from the command line:

```
./gradlew assembleDebug
```

## Status

Early scaffold only — no movie catalog, browsing, or playback screens yet.
