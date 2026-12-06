# Chips in Jetpack Compose

Assist, filter, input and suggestion chips for small actions, filters and tags.

## Chip

**Small actions, filters and tags.** A chip is a compact element that triggers an action, toggles a filter, represents typed input or offers a suggestion. Material 3 has four types, one for each job.

**When to use**

- Assist for a smart action related to the content (Add to calendar).
- Filter in a row for multi-select filtering of a list (Vegan, Quick).
- Input for items people entered, such as tags or recipients, removable with a close icon.
- Suggestion for quick replies or search suggestions that the user may tap instead of typing.

**Avoid**

- Chips as the main call to action: use a button.
- Long labels: chips are one short line, two or three words at most.
- Many chips in one row without wrapping or scrolling; they get cut off on narrow phones.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Assist**<br>An action with a leading icon. | <img src="screenshots/chip-assist.png" width="240" alt="Chip, Assist"> | <img src="screenshots/chip-assist-dark.png" width="240" alt="Chip, Assist"> | [`AssistChipSample`](Chips.kt#L28-L38) |
| **Filter**<br>Multi-select; a check mark shows what is on. | <img src="screenshots/chip-filter.png" width="240" alt="Chip, Filter"> | <img src="screenshots/chip-filter-dark.png" width="240" alt="Chip, Filter"> | [`FilterChipsSample`](Chips.kt#L40-L58) |
| **Input**<br>Tap a chip to remove it. | <img src="screenshots/chip-input.png" width="240" alt="Chip, Input"> | <img src="screenshots/chip-input-dark.png" width="240" alt="Chip, Input"> | [`InputChipsSample`](Chips.kt#L60-L76) |
| **Suggestion**<br>Quick replies the user can tap. | <img src="screenshots/chip-suggestion.png" width="240" alt="Chip, Suggestion"> | <img src="screenshots/chip-suggestion-dark.png" width="240" alt="Chip, Suggestion"> | [`SuggestionChipsSample`](Chips.kt#L78-L87) |

Official guide: [Chip](https://developer.android.com/develop/ui/compose/components/chip)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
