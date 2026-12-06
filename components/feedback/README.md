# Feedback in Jetpack Compose

Progress indicators, snackbars, badges and empty or error states.

## Progress indicators

**Show that work is under way.** Progress indicators tell people the app is busy. Determinate ones show how far along it is; indeterminate ones just show that something is happening.

**When to use**

- Determinate when you know the progress: uploads, downloads, multi-step forms.
- Indeterminate when the duration is unknown: loading a screen, checking for updates.
- Linear for a whole screen or a card; circular for a small area or inside a button.

**Avoid**

- An indeterminate indicator for work that takes more than a few seconds and could report progress.
- Showing several indicators on one screen for the same load.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Linear**<br>Pass progress as a lambda to avoid recomposing the parent. | <img src="screenshots/progress-linear.png" width="240" alt="Progress indicators, Linear"> | <img src="screenshots/progress-linear-dark.png" width="240" alt="Progress indicators, Linear"> | [`LinearProgressSample`](Feedback.kt#L32-L39) |
| **Linear, indeterminate**<br>Animates until the work is done. | <img src="screenshots/progress-linear-indeterminate.png" width="240" alt="Progress indicators, Linear, indeterminate"> | <img src="screenshots/progress-linear-indeterminate-dark.png" width="240" alt="Progress indicators, Linear, indeterminate"> | [`IndeterminateLinearProgressSample`](Feedback.kt#L41-L48) |
| **Circular**<br>Compact, good beside a label. | <img src="screenshots/progress-circular.png" width="240" alt="Progress indicators, Circular"> | <img src="screenshots/progress-circular-dark.png" width="240" alt="Progress indicators, Circular"> | [`CircularProgressSample`](Feedback.kt#L50-L57) |
| **Circular, indeterminate**<br>The usual loading spinner. | <img src="screenshots/progress-circular-indeterminate.png" width="240" alt="Progress indicators, Circular, indeterminate"> | <img src="screenshots/progress-circular-indeterminate-dark.png" width="240" alt="Progress indicators, Circular, indeterminate"> | [`IndeterminateCircularProgressSample`](Feedback.kt#L59-L66) |

Official guide: [Progress indicators](https://developer.android.com/develop/ui/compose/components/progress)

## Snackbar

**A short message after an action.** A snackbar briefly tells people the result of something they did, and can offer one action such as Undo. It does not block the screen.

**When to use**

- Confirming an action that finished (Message sent).
- Offering to undo a destructive action (Photo deleted, Undo).
- In real screens, show it with SnackbarHost and SnackbarHostState inside a Scaffold.

**Avoid**

- Errors people must act on: use an inline message or a dialog.
- More than one action or long text.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Message only**<br>One short line of text. | <img src="screenshots/snackbar-basic.png" width="240" alt="Snackbar, Message only"> | <img src="screenshots/snackbar-basic-dark.png" width="240" alt="Snackbar, Message only"> | [`SnackbarSample`](Feedback.kt#L68-L74) |
| **With action**<br>A text button on the end, such as Undo. | <img src="screenshots/snackbar-action.png" width="240" alt="Snackbar, With action"> | <img src="screenshots/snackbar-action-dark.png" width="240" alt="Snackbar, With action"> | [`SnackbarActionSample`](Feedback.kt#L76-L87) |

Official guide: [Snackbar](https://developer.android.com/develop/ui/compose/components/snackbar)

## Badge

**A small count or dot on an icon.** A badge marks an icon with new or unread items. A dot says that something is new; a number says how many.

**When to use**

- Unread counts on navigation items and toolbar icons.
- A plain dot when the exact number does not matter.

**Avoid**

- Large numbers: show 99+ instead of the exact count.
- Badges on many icons at once: they stop meaning anything.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Dot and counts**<br>BadgedBox places the badge on the icon's corner. | <img src="screenshots/badge-badged-box.png" width="240" alt="Badge, Dot and counts"> | <img src="screenshots/badge-badged-box-dark.png" width="240" alt="Badge, Dot and counts"> | [`BadgeSample`](Feedback.kt#L89-L103) |

Official guide: [Badge](https://developer.android.com/develop/ui/compose/components/badges)

## Empty and error states

**Say what happened and what to do.** An empty or error state replaces content that cannot be shown. It uses an icon, a short title, one line of explanation and a button for the next step.

**When to use**

- A list or search with no results yet (No messages yet).
- A failed load, such as no connection, with a Try again button.

**Avoid**

- A blank screen with no explanation.
- Technical error codes as the only text.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Empty**<br>Explain why it is empty and offer a first step. | <img src="screenshots/empty-error-state-empty.png" width="240" alt="Empty and error states, Empty"> | <img src="screenshots/empty-error-state-empty-dark.png" width="240" alt="Empty and error states, Empty"> | [`EmptyStateSample`](Feedback.kt#L105-L128) |
| **Error**<br>Name the problem and offer a retry. | <img src="screenshots/empty-error-state-error.png" width="240" alt="Empty and error states, Error"> | <img src="screenshots/empty-error-state-error-dark.png" width="240" alt="Empty and error states, Error"> | [`ErrorStateSample`](Feedback.kt#L130-L153) |

Official guide: [Empty and error states](https://developer.android.com/develop/ui/compose/designsystems/material3)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
