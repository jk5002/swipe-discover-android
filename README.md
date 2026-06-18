# Swipe Discover — Edinburgh Fringe 2026

A Tinder-style venue discovery app for Edinburgh Fringe 2026, built with pure Kotlin + Jetpack Compose.

## Requirements

- Android Studio Ladybug or newer
- JDK 17
- Android SDK 35 (compile), minSdk 26

## Build

```bash
# From the project root
./gradlew assembleDebug
```

Or open in Android Studio and click Run.

## Architecture

- **Single Activity** with Jetpack Navigation Compose
- **ViewModel** (AppViewModel) holds all state via StateFlow
- **Material 3** theming with static light/dark color schemes
- No third-party dependencies beyond AndroidX

## Screens

| Screen | Route | Description |
|--------|-------|-------------|
| Landing | `landing` | Auth entry point with Google / email sign-in |
| Discover | `discover` | Swipeable card stack with gesture detection |
| Trip Board | `trip_board` | 2-column grid of saved venues with filter chips |
| Profile | `profile` | Stats, category preference bars, settings rows |
| Settings | `settings` | Dark theme toggle, notification + privacy toggles |

## Swipe Gestures

Cards on the Discover screen respond to drag gestures:
- Drag **right** past threshold (300px) → Like (saves venue)
- Drag **left** past threshold → Nope (discards venue)
- Release before threshold → snap back with spring animation
- LIKE / NOPE stamps fade in based on drag distance

## Package Structure

```
com.swipediscover.app/
├── MainActivity.kt          — NavHost + BottomNavigation
├── model/
│   └── Venue.kt             — Data model + sample data
├── viewmodel/
│   └── AppViewModel.kt      — StateFlow state management
└── ui/
    ├── theme/
    │   ├── Color.kt
    │   └── Theme.kt
    └── screen/
        ├── LandingScreen.kt
        ├── DiscoverScreen.kt
        ├── TripBoardScreen.kt
        ├── ProfileScreen.kt
        └── SettingsScreen.kt
```

## Colours

| Token | Hex | Usage |
|-------|-----|-------|
| Indigo | `#6366F1` | Primary, Like action, selected states |
| Orange | `#F97316` | Nope action, secondary accents |
| Slate | `#94A3B8` | Muted text, unselected nav |
