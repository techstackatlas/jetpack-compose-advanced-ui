# Lists in Jetpack Compose

List items, sticky headers, selection, grids, carousels and swipe to dismiss.

## List item

**One row with text, icons and controls.** ListItem lays out a row with a headline, optional supporting text and leading and trailing content, and handles the Material spacing and one, two or three line heights for you.

**When to use**

- One line for short labels (a folder name with its file count).
- Two lines for a name with a detail (a contact and last seen).
- Three lines when the supporting text can wrap (an email preview); set maxLines on it.
- Trailing Switch or Checkbox for settings; make the whole row clickable.

**Avoid**

- More than three lines of text: use a card or a detail screen.
- Putting several unrelated actions in the trailing slot.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **One line**<br>Leading icon and a short trailing label. | <img src="screenshots/list-item-one-line.png" width="240" alt="List item, One line"> | <img src="screenshots/list-item-one-line-dark.png" width="240" alt="List item, One line"> | [`OneLineListItemSample`](Lists.kt#L52-L60) |
| **Two lines**<br>Supporting text and a trailing action icon. | <img src="screenshots/list-item-two-line.png" width="240" alt="List item, Two lines"> | <img src="screenshots/list-item-two-line-dark.png" width="240" alt="List item, Two lines"> | [`TwoLineListItemSample`](Lists.kt#L62-L81) |
| **Three lines**<br>Overline plus wrapping supporting text. | <img src="screenshots/list-item-three-line.png" width="240" alt="List item, Three lines"> | <img src="screenshots/list-item-three-line-dark.png" width="240" alt="List item, Three lines"> | [`ThreeLineListItemSample`](Lists.kt#L83-L95) |
| **With switch**<br>Clicking the row toggles the switch. | <img src="screenshots/list-item-switch.png" width="240" alt="List item, With switch"> | <img src="screenshots/list-item-switch-dark.png" width="240" alt="List item, With switch"> | [`SwitchListItemSample`](Lists.kt#L97-L108) |

Official guide: [List item](https://developer.android.com/develop/ui/compose/components/list)

## Lazy column

**Long vertical lists that only compose what is visible.** LazyColumn composes and lays out only the rows on screen, so it handles thousands of items. Sticky headers keep the current section title pinned while people scroll.

**When to use**

- Any list of more than a handful of items or of unknown length.
- Grouped data such as contacts by letter or messages by day (stickyHeader).
- Selectable rows with dividers, keeping the selected ids in state.

**Avoid**

- A Column with verticalScroll for long lists: it composes every row at once.
- Putting a LazyColumn inside another vertical scroller: its height becomes unbounded.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Sticky headers**<br>Give it a bounded height; stickyHeader pins each letter. | <img src="screenshots/lazy-column-sticky-header.png" width="240" alt="Lazy column, Sticky headers"> | <img src="screenshots/lazy-column-sticky-header-dark.png" width="240" alt="Lazy column, Sticky headers"> | [`StickyHeaderListSample`](Lists.kt#L110-L134) |
| **Dividers and selection**<br>Tint selected rows and separate rows with HorizontalDivider. | <img src="screenshots/lazy-column-selection.png" width="240" alt="Lazy column, Dividers and selection"> | <img src="screenshots/lazy-column-selection-dark.png" width="240" alt="Lazy column, Dividers and selection"> | [`SelectableListSample`](Lists.kt#L136-L161) |

Official guide: [Lazy column](https://developer.android.com/develop/ui/compose/lists)

## Grids and carousels

**Items laid out in a grid or a horizontal row.** LazyVerticalGrid arranges items in columns and LazyRow scrolls them sideways. Both are lazy, like LazyColumn.

**When to use**

- A grid for photo albums, categories and app shortcuts.
- GridCells.Adaptive when the column count should follow the screen width.
- A LazyRow carousel of cards for a featured section above a vertical feed.

**Avoid**

- Items that need long text; narrow columns truncate it.
- Hiding essential content in a horizontal row where people may not scroll.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Vertical grid**<br>Three fixed columns with 8 dp gaps. | <img src="screenshots/lazy-grid-row-grid.png" width="240" alt="Grids and carousels, Vertical grid"> | <img src="screenshots/lazy-grid-row-grid-dark.png" width="240" alt="Grids and carousels, Vertical grid"> | [`PhotoGridSample`](Lists.kt#L163-L185) |
| **Card carousel**<br>LazyRow with fixed width cards; the next card peeks in. | <img src="screenshots/lazy-grid-row-carousel.png" width="240" alt="Grids and carousels, Card carousel"> | <img src="screenshots/lazy-grid-row-carousel-dark.png" width="240" alt="Grids and carousels, Card carousel"> | [`CardCarouselSample`](Lists.kt#L187-L203) |

Official guide: [Grids and carousels](https://developer.android.com/develop/ui/compose/lists)

## Swipe to dismiss

**Swipe a row to delete or archive it.** SwipeToDismissBox wraps a row and reveals a background while it is dragged. When the swipe passes the threshold your code removes the item.

**When to use**

- Quick delete or archive on rows people clear often (messages, reminders).
- Always pair it with an Undo snackbar.

**Avoid**

- Swipe as the only way to delete: provide a menu or button too, for accessibility.
- Irreversible actions with no undo.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Delete row**<br>Resting state; swiping left shows the red delete background. | <img src="screenshots/swipe-to-dismiss-row.png" width="240" alt="Swipe to dismiss, Delete row"> | <img src="screenshots/swipe-to-dismiss-row-dark.png" width="240" alt="Swipe to dismiss, Delete row"> | [`SwipeToDismissSample`](Lists.kt#L205-L236) |

Official guide: [Swipe to dismiss](https://developer.android.com/develop/ui/compose/touch-input/user-interactions/swipe-to-dismiss)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
