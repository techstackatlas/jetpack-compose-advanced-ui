# Buttons in Jetpack Compose

Filled, tonal, outlined and text buttons, FABs, icon buttons and segmented buttons.

## Button

**The main way to act on a screen.** A button starts an action with one tap: save, send, buy. Material 3 has five styles; the more important the action, the more emphasis its style has.

**When to use**

- Filled for the one most important action on a screen (Save, Continue).
- Tonal or elevated for a strong action that is not the main one.
- Outlined for a secondary action next to a filled one (Cancel next to Save).
- Text for the lowest emphasis: links inside dialogs and cards (Learn more).

**Avoid**

- More than one filled button on a screen: people can't tell which one matters.
- Labels longer than two or three words; say what happens: "Save changes", not "OK".

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Filled**<br>Highest emphasis: the main action. | <img src="screenshots/button-filled.png" width="240" alt="Button, Filled"> | <img src="screenshots/button-filled-dark.png" width="240" alt="Button, Filled"> | [`FilledButtonSample`](Buttons.kt#L46-L52) |
| **Filled tonal**<br>Softer than filled; still stands out. | <img src="screenshots/button-tonal.png" width="240" alt="Button, Filled tonal"> | <img src="screenshots/button-tonal-dark.png" width="240" alt="Button, Filled tonal"> | [`TonalButtonSample`](Buttons.kt#L54-L60) |
| **Outlined**<br>Medium emphasis, often next to a filled button. | <img src="screenshots/button-outlined.png" width="240" alt="Button, Outlined"> | <img src="screenshots/button-outlined-dark.png" width="240" alt="Button, Outlined"> | [`OutlinedButtonSample`](Buttons.kt#L62-L68) |
| **Text**<br>Lowest emphasis, for dialogs and cards. | <img src="screenshots/button-text.png" width="240" alt="Button, Text"> | <img src="screenshots/button-text-dark.png" width="240" alt="Button, Text"> | [`TextButtonSample`](Buttons.kt#L70-L76) |
| **Elevated**<br>Tonal with a shadow, for busy backgrounds. | <img src="screenshots/button-elevated.png" width="240" alt="Button, Elevated"> | <img src="screenshots/button-elevated-dark.png" width="240" alt="Button, Elevated"> | [`ElevatedButtonSample`](Buttons.kt#L78-L84) |
| **With icon**<br>An icon makes the action quicker to spot. | <img src="screenshots/button-icon.png" width="240" alt="Button, With icon"> | <img src="screenshots/button-icon-dark.png" width="240" alt="Button, With icon"> | [`IconLabelButtonSample`](Buttons.kt#L86-L97) |
| **Loading**<br>Disable the button and show progress while the work runs. | <img src="screenshots/button-loading.png" width="240" alt="Button, Loading"> | <img src="screenshots/button-loading-dark.png" width="240" alt="Button, Loading"> | [`LoadingButtonSample`](Buttons.kt#L99-L116) |

Official guide: [Button](https://developer.android.com/develop/ui/compose/components/button)

## Floating action button

**The screen's primary action, always in reach.** A FAB floats above the content, usually bottom-right, for the one action people come to the screen to do: write an email, add a note, start a route.

**When to use**

- One clear primary action on a screen with a list or a map (New note).
- Extended FAB (icon and label) when the icon alone is not obvious.
- Small FAB next to a regular one, or on small screens; large FAB on tablets.

**Avoid**

- Minor or destructive actions (Delete, Settings).
- More than one FAB on a screen.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Regular**<br>Put it in Scaffold(floatingActionButton = …). | <img src="screenshots/fab-regular.png" width="240" alt="Floating action button, Regular"> | <img src="screenshots/fab-regular-dark.png" width="240" alt="Floating action button, Regular"> | [`FabSample`](Buttons.kt#L118-L124) |
| **Small, regular, large**<br>Same action, three sizes. | <img src="screenshots/fab-sizes.png" width="240" alt="Floating action button, Small, regular, large"> | <img src="screenshots/fab-sizes-dark.png" width="240" alt="Floating action button, Small, regular, large"> | [`FabSizesSample`](Buttons.kt#L126-L134) |
| **Extended**<br>Icon and label; shrink it to a FAB while scrolling. | <img src="screenshots/fab-extended.png" width="240" alt="Floating action button, Extended"> | <img src="screenshots/fab-extended-dark.png" width="240" alt="Floating action button, Extended"> | [`ExtendedFabSample`](Buttons.kt#L136-L144) |

Official guide: [Floating action button](https://developer.android.com/develop/ui/compose/components/fab)

## Icon button

**Compact actions in toolbars and cards.** An icon button is an icon people can tap: toolbars, list rows and cards use them for actions that a familiar icon explains on its own.

**When to use**

- Toolbar actions: search, share, more.
- On/off actions: favourite, bookmark (IconToggleButton).
- A filled icon button for the most important icon action.

**Avoid**

- Icons people don't know: use a labelled button instead.
- Leaving out contentDescription: screen readers say nothing.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Standard and filled**<br>48 dp touch target even when the icon is 24 dp. | <img src="screenshots/icon-button-standard.png" width="240" alt="Icon button, Standard and filled"> | <img src="screenshots/icon-button-standard-dark.png" width="240" alt="Icon button, Standard and filled"> | [`IconButtonsSample`](Buttons.kt#L146-L157) |
| **Toggle**<br>Change both the icon and its description with the state. | <img src="screenshots/icon-button-toggle.png" width="240" alt="Icon button, Toggle"> | <img src="screenshots/icon-button-toggle-dark.png" width="240" alt="Icon button, Toggle"> | [`ToggleIconButtonSample`](Buttons.kt#L159-L170) |

Official guide: [Icon button](https://developer.android.com/develop/ui/compose/components/icon-button)

## Segmented button

**Pick one of a few options.** A segmented button lets people choose one (or several) of two to five options, or switch views: day, week, month.

**When to use**

- Two to five short options shown side by side.
- Switching how content is shown (list or grid, day or week).

**Avoid**

- More than five options or long labels: use a dropdown menu.
- Starting an action: segmented buttons choose, they don't do.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Single choice**<br>MultiChoiceSegmentedButtonRow lets people pick several. | <img src="screenshots/segmented-button-single.png" width="240" alt="Segmented button, Single choice"> | <img src="screenshots/segmented-button-single-dark.png" width="240" alt="Segmented button, Single choice"> | [`SegmentedButtonSample`](Buttons.kt#L172-L188) |

Official guide: [Segmented button](https://developer.android.com/develop/ui/compose/components/segmented-button)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
