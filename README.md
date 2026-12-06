<div align="center">

<a href="https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio&utm_source=github&utm_medium=readme&utm_campaign=jetpack-compose-advanced-ui"><img src="docs/app-icon.png" width="112" alt="Learn Kotlin App Development app icon"></a>

# Jetpack Compose Advanced UI

**99 Material 3 component samples in Kotlin, each with its real screenshot, light and dark.**
Buttons, text fields, lists, dialogs, navigation, animation, gestures and Canvas — copy, paste, ship.

![Kotlin](https://img.shields.io/badge/Kotlin-2.4-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.09-4285F4?logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-1.4-2F66E0)
![minSdk](https://img.shields.io/badge/minSdk-24-3DDC84?logo=android&logoColor=white)
![License](https://img.shields.io/badge/License-Apache%202.0-blue)

<a href="https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio&utm_source=github&utm_medium=readme&utm_campaign=jetpack-compose-advanced-ui"><img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" height="72" alt="Get it on Google Play"></a>

</div>

![Jetpack Compose Material 3 components: buttons, navigation bar, text field, chips, dialog, Canvas charts](docs/showcase.png)

## What's inside

- **12 categories, 43 components, 99 standard designs.** Every sample is a small, self-contained `@Composable` you can
  paste into your project.
- **Real screenshots.** Each picture is drawn by that exact code on an Android phone, in light and dark theme, by an
  instrumented test — no mock-ups.
- **When to use what.** Each component comes with what it's for, when to use it, when not to, and a link to the
  official Android guide.
- **Projects.** Full screens (sign-in, settings, a shop with a cart) that put the components together.
- **Android Studio guide.** The tools that save time: Compose Preview, Live Edit, Layout Inspector, App Inspection,
  the Profiler, Baseline Profiles and the shortcuts worth learning.

## Learn it in the app

This repository is the sample project behind the **UI Kit** in
[**Learn Kotlin App Development**](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio&utm_source=github&utm_medium=readme&utm_campaign=jetpack-compose-advanced-ui) by TechStack Atlas: an advanced Android course in Kotlin and Jetpack
Compose with 114 lessons, quizzes and interview prep. In the app you can browse every component, switch between the
picture, the code and the guide, and copy the code in one tap.

<a href="https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio&utm_source=github&utm_medium=readme&utm_campaign=jetpack-compose-advanced-ui"><img src="docs/feature-graphic.png" alt="Learn Kotlin App Development: build modern Android apps in Kotlin" width="720"></a>

## Catalog

<!-- catalog:start -->
| Category | Components | Samples |
|---|---|---|
| [Buttons](components/buttons) | Button, Floating action button, Icon button, Segmented button | 13 |
| [Text fields](components/text-fields) | Text field, Password and code fields, Search bar, Exposed dropdown menu | 11 |
| [Selection controls](components/selection) | Checkbox, Radio button, Switch, Slider | 9 |
| [Chips](components/chips) | Chip | 4 |
| [Cards](components/cards) | Card, Media card, Expandable card | 6 |
| [Lists](components/lists) | List item, Lazy column, Grids and carousels, Swipe to dismiss | 9 |
| [Dialogs and sheets](components/dialogs) | Alert dialog, Custom dialog, Modal bottom sheet, Date picker, Time picker | 8 |
| [Navigation](components/navigation) | Top app bar, Navigation bar, Navigation rail, Tabs, Navigation drawer | 11 |
| [Feedback](components/feedback) | Progress indicators, Snackbar, Badge, Empty and error states | 9 |
| [Animation](components/animation) | Animated visibility and size, State-driven animations, Animated content changes | 7 |
| [Gestures](components/gestures) | Tap gestures, Drag and transform, Pull to refresh | 6 |
| [Custom UI](components/custom-ui) | Canvas drawing, Custom layout, Draw modifiers and effects | 6 |

**Android Studio guide:** [Compose tools](guide/compose-tools.toml) · [Debugging](guide/debugging.toml) · [App Inspection](guide/app-inspection.toml) · [Performance and quality](guide/performance.toml) · [Build, run and devices](guide/build-and-run.toml) · [Shortcuts that save hours](guide/shortcuts.toml)

**Projects:** [Sign-in screen](projects/sign-in) · [Settings screen](projects/settings) · [Shop home with cart](projects/shop)
<!-- catalog:end -->

![Projects: a sign-in screen, a settings screen and a shop home built with Jetpack Compose](docs/projects.png)

## Run it

1. Open the folder in a recent Android Studio and let Gradle sync.
2. Open any file in `components/` and use **Split** view to see its previews, or run the **app** configuration to browse
   every sample on a phone or emulator.
3. Copy a sample function into your project. Samples only use `MaterialTheme` colours, so they pick up your theme.

Requirements: JDK 17, Android SDK 37. The samples work on Android 7.0 (API 24) and newer.

## How it's built

| Path | What it is |
|---|---|
| `components/<category>/` | The samples (`*.kt`) and `catalog.toml`: what each component is for and when to use it |
| `components/<category>/screenshots/` | Pictures rendered on a device, light and dark |
| `projects/<project>/` | Full screens built from the components |
| `guide/` | The Android Studio guide |
| `app/` | A small app that shows every sample, and the test that renders the screenshots |
| `tool/catalog.py` | Checks the catalog, writes the READMEs and renders the screenshots |
| `tool/readme_graphics.py` | Draws the README pictures from the real screenshots |

Want to add a sample? See [CONTRIBUTING.md](CONTRIBUTING.md).

## Keywords

Jetpack Compose examples · Material 3 components · Compose UI samples · Kotlin Android UI · Compose Canvas ·
Compose animation · LazyColumn · ModalBottomSheet · NavigationBar · TopAppBar · TextField · DatePicker · Android
Studio tips

## License

Apache License 2.0 — see [LICENSE](LICENSE). The app icon and graphics in `docs/` are © TechStack Atlas and are not
covered by the license.
