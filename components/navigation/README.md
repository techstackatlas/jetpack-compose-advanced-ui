# Navigation in Jetpack Compose

Top app bars, navigation bar, rail, drawer and tabs.

## Top app bar

**Title and actions at the top of a screen.** A top app bar shows the screen title, a navigation icon (back or menu) and a few actions. Larger variants collapse to a small bar as the content scrolls.

**When to use**

- Small bar for most screens: title, back arrow and one or two actions.
- Center-aligned for top-level screens with a single action on each side.
- Medium or large bar for long lists, with a scroll behavior so the bar collapses while scrolling.
- Put the less common actions in an overflow menu behind a More icon.

**Avoid**

- More than three actions in the bar: move the rest into an overflow menu.
- Long titles: they are truncated, so keep them to a few words.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Small**<br>Title only; the default for most screens. | <img src="screenshots/top-app-bar-small.png" width="240" alt="Top app bar, Small"> | <img src="screenshots/top-app-bar-small-dark.png" width="240" alt="Top app bar, Small"> | [`SmallTopAppBarSample`](Navigation.kt#L59-L69) |
| **Center-aligned**<br>Centered title for top-level screens. | <img src="screenshots/top-app-bar-center-aligned.png" width="240" alt="Top app bar, Center-aligned"> | <img src="screenshots/top-app-bar-center-aligned-dark.png" width="240" alt="Top app bar, Center-aligned"> | [`CenterAlignedTopAppBarSample`](Navigation.kt#L71-L81) |
| **With icons**<br>Back arrow, share and overflow actions. | <img src="screenshots/top-app-bar-actions.png" width="240" alt="Top app bar, With icons"> | <img src="screenshots/top-app-bar-actions-dark.png" width="240" alt="Top app bar, With icons"> | [`TopAppBarActionsSample`](Navigation.kt#L83-L110) |
| **Medium**<br>Collapses to a small bar when the list scrolls. | <img src="screenshots/top-app-bar-medium.png" width="240" alt="Top app bar, Medium"> | <img src="screenshots/top-app-bar-medium-dark.png" width="240" alt="Top app bar, Medium"> | [`MediumTopAppBarSample`](Navigation.kt#L112-L137) |
| **Large**<br>Tallest title; same scroll behavior as medium. | <img src="screenshots/top-app-bar-large.png" width="240" alt="Top app bar, Large"> | <img src="screenshots/top-app-bar-large-dark.png" width="240" alt="Top app bar, Large"> | [`LargeTopAppBarSample`](Navigation.kt#L139-L154) |

Official guide: [Top app bar](https://developer.android.com/develop/ui/compose/components/app-bars)

## Navigation bar

**Switch between top-level destinations.** A navigation bar sits at the bottom of a phone screen and lets people jump between three to five top-level destinations. Items can carry badges for unread counts.

**When to use**

- Three to five destinations of equal importance (Home, Search, Inbox).
- A badge on an item when something new is waiting there.

**Avoid**

- More than five destinations: use a navigation drawer.
- Actions that are not destinations: use buttons or a FAB.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With badge**<br>Wrap the icon in BadgedBox to show a count. | <img src="screenshots/navigation-bar-badges.png" width="240" alt="Navigation bar, With badge"> | <img src="screenshots/navigation-bar-badges-dark.png" width="240" alt="Navigation bar, With badge"> | [`BadgedNavigationBarSample`](Navigation.kt#L156-L179) |

Official guide: [Navigation bar](https://developer.android.com/develop/ui/compose/components/navigation-bar)

## Navigation rail

**Side navigation for tablets and foldables.** A navigation rail is a slim vertical bar of destinations along the start edge of the screen, used where there is room beside the content.

**When to use**

- Tablets, foldables and landscape windows with three to seven destinations.
- Switch from a navigation bar to a rail when the window gets wider.

**Avoid**

- Phones in portrait: a navigation bar is easier to reach.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Rail**<br>Icons with labels in a vertical strip. | <img src="screenshots/navigation-rail-rail.png" width="240" alt="Navigation rail, Rail"> | <img src="screenshots/navigation-rail-rail-dark.png" width="240" alt="Navigation rail, Rail"> | [`NavigationRailSample`](Navigation.kt#L181-L197) |

Official guide: [Navigation rail](https://developer.android.com/develop/ui/compose/components/navigation-rail)

## Tabs

**Switch between sibling views.** Tabs organise related content at the same level and let people switch between it without leaving the screen. Primary tabs control the main content area; secondary tabs refine it.

**When to use**

- Primary tabs under the top app bar for the main sections of a screen.
- Secondary tabs inside a section for a finer split (Overview, Specs, Reviews).
- Scrollable tabs when there are more than about four labels.

**Avoid**

- Tabs that change the app's top-level destination: use a navigation bar.
- Nesting tabs inside tabs.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Primary**<br>Underline indicator; fixed tabs share the width. | <img src="screenshots/tabs-primary.png" width="240" alt="Tabs, Primary"> | <img src="screenshots/tabs-primary-dark.png" width="240" alt="Tabs, Primary"> | [`PrimaryTabsSample`](Navigation.kt#L199-L212) |
| **Secondary**<br>Lighter style for a second level of tabs. | <img src="screenshots/tabs-secondary.png" width="240" alt="Tabs, Secondary"> | <img src="screenshots/tabs-secondary-dark.png" width="240" alt="Tabs, Secondary"> | [`SecondaryTabsSample`](Navigation.kt#L214-L227) |
| **Scrollable**<br>Tabs size to their label and the row scrolls. | <img src="screenshots/tabs-scrollable.png" width="240" alt="Tabs, Scrollable"> | <img src="screenshots/tabs-scrollable-dark.png" width="240" alt="Tabs, Scrollable"> | [`ScrollableTabsSample`](Navigation.kt#L229-L239) |

Official guide: [Tabs](https://developer.android.com/develop/ui/compose/components/tabs)

## Navigation drawer

**A full list of destinations.** A navigation drawer lists many destinations with icons and labels. On phones it slides in as a modal sheet; on large screens it can stay permanently on screen.

**When to use**

- More than five destinations, or destinations of different importance.
- Permanent drawer on large screens, where it is always visible beside the content.
- ModalNavigationDrawer on phones, opened from a menu icon.

**Avoid**

- Three to five destinations: a navigation bar is faster to use.
- Hiding the main destinations of a small app behind a drawer.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Permanent**<br>The same sheet content is used inside a modal drawer. | <img src="screenshots/navigation-drawer-permanent.png" width="240" alt="Navigation drawer, Permanent"> | <img src="screenshots/navigation-drawer-permanent-dark.png" width="240" alt="Navigation drawer, Permanent"> | [`PermanentDrawerSample`](Navigation.kt#L241-L261) |

Official guide: [Navigation drawer](https://developer.android.com/develop/ui/compose/components/drawer)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
