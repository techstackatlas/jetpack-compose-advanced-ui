# Gestures in Jetpack Compose

Taps, drags, pinch and pull to refresh.

## Tap gestures

**Click, double-click and long-press.** Modifier.clickable adds a tap with a ripple and accessibility support; combinedClickable adds double-click and long-click to the same element.

**When to use**

- clickable on any layout that acts like a button, after clip() so the ripple is cut to the shape.
- combinedClickable for secondary actions: double-tap to like, long-press to select.

**Avoid**

- Hiding the only way to do something behind a long-press or double-tap: people won't find it.
- pointerInput { detectTapGestures } just for a click: you lose the ripple, focus and TalkBack actions.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Clickable**<br>clip first so the ripple matches the shape. | <img src="screenshots/tap-gestures-clickable.png" width="240" alt="Tap gestures, Clickable"> | <img src="screenshots/tap-gestures-clickable-dark.png" width="240" alt="Tap gestures, Clickable"> | [`ClickableRippleSample`](Gestures.kt#L60-L75) |
| **Combined clickable**<br>Click, double-click and long-click on one element. | <img src="screenshots/tap-gestures-combined.png" width="240" alt="Tap gestures, Combined clickable"> | <img src="screenshots/tap-gestures-combined-dark.png" width="240" alt="Tap gestures, Combined clickable"> | [`CombinedClickableSample`](Gestures.kt#L77-L98) |

Official guide: [Tap gestures](https://developer.android.com/develop/ui/compose/touch-input/pointer-input/tap-and-press)

## Drag and transform

**Move, slide, pinch and rotate.** draggable follows a finger along one axis, detectDragGestures in pointerInput follows it in two, and transformable handles pinch-zoom, rotation and pan together.

**When to use**

- draggable for one axis: sliders, slide-to-confirm, drawers.
- detectDragGestures for free movement: chips, stickers, reorder handles.
- transformable for zoomable images and maps.

**Avoid**

- Moving things with Modifier.offset(x.dp): use the lambda form offset { } and graphicsLayer { } so dragging does not recompose every frame.
- Forgetting limits: coerceIn keeps the item inside its container.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Draggable chip**<br>detectDragGestures gives the drag amount in pixels. | <img src="screenshots/drag-and-transform-chip.png" width="240" alt="Drag and transform, Draggable chip"> | <img src="screenshots/drag-and-transform-chip-dark.png" width="240" alt="Drag and transform, Draggable chip"> | [`DraggableChipSample`](Gestures.kt#L100-L130) |
| **Slide to confirm**<br>Horizontal draggable clamped to the track. | <img src="screenshots/drag-and-transform-slider.png" width="240" alt="Drag and transform, Slide to confirm"> | <img src="screenshots/drag-and-transform-slider-dark.png" width="240" alt="Drag and transform, Slide to confirm"> | [`SlideToConfirmSample`](Gestures.kt#L132-L164) |
| **Pinch to zoom**<br>One transformable state for zoom, rotation and pan. | <img src="screenshots/drag-and-transform-pinch-zoom.png" width="240" alt="Drag and transform, Pinch to zoom"> | <img src="screenshots/drag-and-transform-pinch-zoom-dark.png" width="240" alt="Drag and transform, Pinch to zoom"> | [`PinchZoomBoxSample`](Gestures.kt#L166-L195) |

Official guide: [Drag and transform](https://developer.android.com/develop/ui/compose/touch-input/pointer-input/drag-swipe-fling)

## Pull to refresh

**Pull a list down to reload.** PullToRefreshBox wraps a scrollable list and shows a progress indicator when people pull down at the top; you decide when refreshing starts and ends.

**When to use**

- Feeds, inboxes and lists whose data comes from the network.
- Keep isRefreshing in your ViewModel so it matches the real loading state.

**Avoid**

- Using it as the only way to reload: add a retry button for errors.
- Wrapping content that does not scroll: the pull gesture needs a scrollable child.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **PullToRefreshBox**<br>Resting state; pull the list down to reload. | <img src="screenshots/pull-to-refresh-box.png" width="240" alt="Pull to refresh, PullToRefreshBox"> | <img src="screenshots/pull-to-refresh-box-dark.png" width="240" alt="Pull to refresh, PullToRefreshBox"> | [`PullToRefreshSample`](Gestures.kt#L197-L220) |

Official guide: [Pull to refresh](https://developer.android.com/develop/ui/compose/components/pull-to-refresh)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
