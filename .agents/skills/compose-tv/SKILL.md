---
name: compose-tv
description: How to write Jetpack Compose for TV code in this repo (tv-material, D-pad focus, Route/Screen structure, Navigation 3, Robolectric screen tests) and where to read up first. Load before writing or reviewing composables, view models or UI tests.
---

# Compose for TV

Visual decisions belong to the `tv-design` skill. `HomeScreen`, `DetailsScreen` and their tests show the screen structure, initial focus, refocusing by id and remote-driven tests in working code.

## Before you write code

Before you use an API this repo does not use yet, read its current reference for the version in `gradle/libs.versions.toml` (context7, or developer.android.com). Do not write it from memory.

Google's [Android skills](https://github.com/android/skills) cover these areas in depth. Use them when installed (`/plugin marketplace add android/skills`, then `/plugin install android-skills@android-skills`):

| The work | Google's skill |
|---|---|
| Lists, rows, focus and tv-material components | `leanback-to-compose-tv-migration` |
| Recomposition, lazy lists, animation | `jetpack-compose-performance` |
| Routes, back stack, saved state | `navigation-3` |
| Test setup | `testing-setup` |

## Rules

- Import components and `MaterialTheme` from `androidx.tv.material3`, never `androidx.compose.material3`. Each library has its own `MaterialTheme`, and the phone one is not optimized for TV interaction. [Compose for TV](https://developer.android.com/training/tv/playback/compose)
- Give the primary element of every screen initial focus: `remember { FocusRequester() }`, `Modifier.focusRequester`, and `requestFocus()` in a `LaunchedEffect`, never in the composable body. [Request focus](https://developer.android.com/develop/ui/compose/touch-input/focus/request-focus)
- A `Row` or `Column` that must remember its focused child needs `Modifier.focusGroup().focusRestorer()`. A lazy list needs only `focusRestorer()`. [Focus restoration](https://developer.android.com/develop/ui/compose/touch-input/focus/focus-restoration)
- To refocus an item after returning to a screen, this template keeps the item's id in `rememberSaveable` and falls back to the first item, as `HomeScreen` does.
- Use `LazyRow`, `LazyColumn` and `LazyVerticalGrid`. The `TvLazy*` layouts were [deprecated and removed](https://developer.android.com/jetpack/androidx/releases/tv) from tv-foundation. Give `items` a stable `key`, so item state survives changes to the data. [Lists](https://developer.android.com/develop/ui/compose/lists)
- Show focus through the component's own `scale`, `border`, `glow` and `colors` parameters from its `*Defaults` object before reaching for `onFocusChanged`. See [`ClickableSurfaceDefaults`](https://developer.android.com/reference/kotlin/androidx/tv/material3/ClickableSurfaceDefaults) and [`CardDefaults`](https://developer.android.com/reference/kotlin/androidx/tv/material3/CardDefaults).
- Match remote keys on Compose `Key` values and the event's `type`, and return `true` only for events you handle, so the rest propagate. [Keyboard commands](https://developer.android.com/develop/ui/compose/touch-input/keyboard-input/commands)
- The remote's Back key pops the back stack through `NavDisplay`'s `onBack`. Draw no on-screen Back button. [TV navigation](https://developer.android.com/training/tv/get-started/navigation)
- Each view model exposes one `StateFlow` of a sealed UI state, built with `stateIn(viewModelScope, WhileUiSubscribed, <loading state>)`. `<Name>Screen.kt` holds `<Name>Route`, which alone sees the view model, and `<Name>Screen`, which takes the state and callbacks.
- Every route is a `@Serializable` member of the sealed `Route : NavKey`.
- User-visible text comes from `res/values/strings.xml`.

## Tests

- Screen tests run on Robolectric with `createComposeRule(ComposeUiTestConfig(inputMode = InputMode.Keyboard))` from `androidx.compose.ui.test.junit4.v2`. The v2 rules start every test in touch mode. [Migrate to v2](https://developer.android.com/develop/ui/compose/testing/migrate-v2)
- Drive screens like a remote, `onRoot().performKeyInput { pressKey(Key.DirectionDown) }` and `Key.DirectionCenter` to select, and assert what the viewer sees: displayed text, the focused node, values a callback received.
- A test that renders images adds `FakeImageLoaderRule`, so no test reaches the network.
