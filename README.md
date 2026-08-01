# Zipx Movies

A native Amazon Fire TV / Android TV streaming app built with Kotlin and Jetpack Compose for TV.

The codebase is adapted from Google's official
[JetStreamCompose](https://github.com/android/tv-samples/tree/main/JetStreamCompose) TV sample
(Apache 2.0 — see [LICENSES.md](LICENSES.md) and the per-file license headers), rebranded and
restructured as the foundation for Zipx Movies. It keeps the sample's proven TV architecture:
Compose for TV components, D-pad focus management, featured hero carousel, horizontal content
rows, immersive movie cards, and Navigation Compose.

## Current status

Working base template. The app launches on Android TV / Fire TV with mock catalog data
(bundled JSON assets) and supports full remote navigation:

- **Dashboard** with top navigation: Home, Categories, Movies, TV Shows, My List, Search
- **Home** — featured carousel, trending/top-10 rows
- **Movie details** — backdrop, metadata, cast & crew, similar titles
- **Native video player** — Media3/ExoPlayer with TV transport controls
- **Search**, **Categories**, **My List** (favourites), **Profile/Settings** sections
- **Placeholders** wired into navigation for TV show details (season/episode picker)
  and a WebView-based player

Not yet implemented (next phases): TMDB integration, real season/episode data,
Continue Watching persistence, full settings, web player provider support.

## Tech stack

- Kotlin 2.1, Gradle Kotlin DSL, AGP 8.8
- Jetpack Compose + [Compose for TV](https://developer.android.com/jetpack/androidx/releases/tv) (`androidx.tv:tv-material`)
- [Media3 / ExoPlayer](https://developer.android.com/media/media3/exoplayer)
- Hilt dependency injection, ViewModels, StateFlow, Navigation Compose
- Coil for images, kotlinx.serialization for JSON

## Project configuration

- Application ID / namespace: `com.zipx.movies.tv`
- minSdk 23 (covers older Fire OS hardware) · compile/target SDK 35
- Landscape-only, Leanback launcher entry, touchscreen not required
- No Google Play Services dependencies — Fire TV compatible

## Building

Requires Android Studio (Ladybug or newer) or a JDK 17+ command line with the Android SDK
(platform 35) installed.

```
./gradlew assembleDebug
```

Install on a device (Fire TV: enable ADB debugging in Developer Options):

```
adb connect <fire-tv-ip>:5555
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Module layout

```
app/src/main/java/com/zipx/movies/tv/
├── MainActivity.kt              # Single activity; splash screen + remote key logging
├── ZipxMoviesApplication.kt     # Hilt application
├── data/                        # Entities, JSON models, repositories (mock asset-backed)
└── presentation/
    ├── App.kt                   # Root NavHost
    ├── common/                  # Shared cards, rows, loading/error views
    ├── screens/                 # dashboard, home, movies, shows, search,
    │                            # favourites, profile, videoPlayer, webPlayer…
    ├── theme/                   # TV theme, typography, focus styling
    └── utils/                   # Focus/scroll helpers, gradients, padding
```

## TMDB (upcoming)

The TMDB API layer will read its key from `local.properties` (never committed):

```
# local.properties
TMDB_API_KEY=your_key_here
```

Without a key the app will continue to run on bundled mock data.
