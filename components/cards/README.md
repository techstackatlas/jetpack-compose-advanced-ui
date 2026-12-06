# Cards in Jetpack Compose

Filled, elevated and outlined cards, media cards, clickable cards and expandable cards.

## Card

**A container for one group of related content.** A card groups related content and actions about a single subject, such as an article, a setting or a summary. Material 3 has three styles that differ in how the card separates from the background.

**When to use**

- Filled for a quiet container that sits well on any surface (a status message).
- Elevated for a card that should stand out from a plain background (a summary).
- Outlined for cards in a dense list or on a surface that already has a shadow.
- Pass onClick when the whole card opens a detail screen, and keep the actions inside as text buttons.

**Avoid**

- Cards inside cards: the nesting hides which area is tappable.
- A card for a single line of text; use a list item or plain text instead.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Filled**<br>Tinted container, no shadow. | <img src="screenshots/card-filled.png" width="240" alt="Card, Filled"> | <img src="screenshots/card-filled-dark.png" width="240" alt="Card, Filled"> | [`FilledCardSample`](Cards.kt#L38-L50) |
| **Elevated**<br>A shadow lifts it off the background. | <img src="screenshots/card-elevated.png" width="240" alt="Card, Elevated"> | <img src="screenshots/card-elevated-dark.png" width="240" alt="Card, Elevated"> | [`ElevatedCardSample`](Cards.kt#L52-L64) |
| **Outlined**<br>A thin border instead of a shadow. | <img src="screenshots/card-outlined.png" width="240" alt="Card, Outlined"> | <img src="screenshots/card-outlined-dark.png" width="240" alt="Card, Outlined"> | [`OutlinedCardSample`](Cards.kt#L66-L78) |
| **Clickable with actions**<br>The card opens the article; the buttons act on it. | <img src="screenshots/card-clickable.png" width="240" alt="Card, Clickable with actions"> | <img src="screenshots/card-clickable-dark.png" width="240" alt="Card, Clickable with actions"> | [`ClickableActionCardSample`](Cards.kt#L80-L99) |

Official guide: [Card](https://developer.android.com/develop/ui/compose/components/card)

## Media card

**A card led by a picture.** A media card puts an image or illustration on top of a title and a short description. It is how content such as places, recipes and articles is shown in a browsable feed.

**When to use**

- Content where the picture helps people choose (travel, food, news).
- A fixed image height keeps rows of cards aligned in a feed.

**Avoid**

- Decorative images that carry no meaning; they only push the text down.
- Text over a photo without a scrim: contrast depends on the image.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Media on top**<br>Swap the Box for an Image in your own app. | <img src="screenshots/media-card-media.png" width="240" alt="Media card, Media on top"> | <img src="screenshots/media-card-media-dark.png" width="240" alt="Media card, Media on top"> | [`MediaCardSample`](Cards.kt#L101-L124) |

Official guide: [Media card](https://developer.android.com/develop/ui/compose/components/card)

## Expandable card

**Details that open on demand.** An expandable card shows a title and reveals more content when people tap its toggle. State lives in the composable and AnimatedVisibility animates the change.

**When to use**

- Secondary details that most people do not need on first view (an address, terms).
- A short list of cards where each can open independently.

**Avoid**

- Hiding the information people need to finish a task.
- Long content that should have its own screen.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Expanded**<br>The icon button flips between expand and collapse. | <img src="screenshots/expandable-card-expanded.png" width="240" alt="Expandable card, Expanded"> | <img src="screenshots/expandable-card-expanded-dark.png" width="240" alt="Expandable card, Expanded"> | [`ExpandableCardSample`](Cards.kt#L126-L154) |

Official guide: [Expandable card](https://developer.android.com/develop/ui/compose/animation/composables-modifiers)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
