# Project Status — Swipe Discover Android

*Snapshot: 2026-07-02*

## What it is
Native Android version of Swipe Discover for the Edinburgh Fringe 2026 beta. Pure Kotlin + Jetpack Compose, Material 3, single-Activity with Navigation Compose, StateFlow ViewModel. No third-party deps beyond AndroidX. JDK 17, SDK 35 / minSdk 26.

## Built so far
- Full screen set: Landing, Discover (swipe deck with LIKE/NOPE drag stamps), Trip Board, Profile, Settings
- AppViewModel StateFlow state management + Venue sample-data model
- Static light/dark Material 3 theming (Indigo/Orange/Slate palette)
- Windows/Gradle build fixed; project scaffold complete (`./gradlew assembleDebug` works)

## Outstanding / next steps
- Uncommitted WIP: `ui/theme/Type.kt` (typography), custom fonts (`res/font/`), venue hero drawables — commit or discard
- Still on sample data — no backend/API integration yet (web app's FastAPI backend is the obvious target)
- No auth; no real venue photos pipeline
- Beta distribution path (Play internal testing) not set up

## GitHub
- Remote: https://github.com/jk5002/swipe-discover-android.git
- Sync: 4 untracked files (theme/font/drawable WIP) as of snapshot

## Archive log
- Nothing archived (2026-07-02 tidy pass — untracked files are active WIP, not stale).
