# Animation in Jetpack Compose

Visibility, state-driven values, content changes, transitions and infinite animations.

## Animated visibility and size

**Show, hide and resize with motion.** AnimatedVisibility runs an enter and exit animation when a boolean flips, and animateContentSize smoothly follows any change in a layout's size, such as text that expands.

**When to use**

- Showing or hiding a block of content: details, banners, error messages.
- Combine effects with plus: fadeIn() + expandVertically() so the items below slide instead of jumping.
- animateContentSize() on a container whose content grows or shrinks, like expandable text.

**Avoid**

- Hiding content in a long list: use Modifier.animateItem() inside LazyColumn instead.
- Putting animateContentSize after size modifiers such as padding: place it first, so it sees the final size.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **AnimatedVisibility**<br>Fade and expand in, fade and shrink out. | <img src="screenshots/animated-visibility-visibility.png" width="240" alt="Animated visibility and size, AnimatedVisibility"> | <img src="screenshots/animated-visibility-visibility-dark.png" width="240" alt="Animated visibility and size, AnimatedVisibility"> | [`AnimatedVisibilitySample`](Animation.kt#L67-L85) |
| **Expandable text**<br>animateContentSize animates the maxLines change. | <img src="screenshots/animated-visibility-expandable-text.png" width="240" alt="Animated visibility and size, Expandable text"> | <img src="screenshots/animated-visibility-expandable-text-dark.png" width="240" alt="Animated visibility and size, Expandable text"> | [`ExpandableTextSample`](Animation.kt#L87-L102) |

Official guide: [Animated visibility and size](https://developer.android.com/develop/ui/compose/animation/composables-modifiers)

## State-driven animations

**Values that glide to their new target.** animate*AsState turns one target value into an animated one, and updateTransition drives several values from one state so they stay in sync. rememberInfiniteTransition repeats forever for loading or live indicators.

**When to use**

- animateDpAsState or animateColorAsState for one or two properties that depend on a state.
- updateTransition when size, colour and elevation must change together (selected cards).
- rememberInfiniteTransition for pulses and shimmers that run while the screen is visible.

**Avoid**

- Reading an animated value in composition for every frame: read it inside graphicsLayer { } or drawBehind { } so only draw runs, not recomposition.
- Infinite animations on many list items at once: they keep the frame clock running and drain the battery.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **animate*AsState**<br>Size and colour follow the selected state. | <img src="screenshots/animate-as-state-toggle.png" width="240" alt="State-driven animations, animate*AsState"> | <img src="screenshots/animate-as-state-toggle-dark.png" width="240" alt="State-driven animations, animate*AsState"> | [`AnimateAsStateToggleSample`](Animation.kt#L104-L128) |
| **updateTransition**<br>Border, elevation and scale animate as one transition. | <img src="screenshots/animate-as-state-transition.png" width="240" alt="State-driven animations, updateTransition"> | <img src="screenshots/animate-as-state-transition-dark.png" width="240" alt="State-driven animations, updateTransition"> | [`SelectableCardTransitionSample`](Animation.kt#L184-L211) |
| **Infinite transition**<br>A halo that grows and fades; read in graphicsLayer to skip recomposition. | <img src="screenshots/animate-as-state-pulse.png" width="240" alt="State-driven animations, Infinite transition"> | <img src="screenshots/animate-as-state-pulse-dark.png" width="240" alt="State-driven animations, Infinite transition"> | [`PulsingDotSample`](Animation.kt#L213-L235) |

Official guide: [State-driven animations](https://developer.android.com/develop/ui/compose/animation/value-based)

## Animated content changes

**Swap content with a transition.** AnimatedContent and Crossfade animate between different content when a state changes: AnimatedContent lets you describe the motion, Crossfade only fades.

**When to use**

- AnimatedContent for counters, prices and steps where direction matters (slide up when the value grows).
- Crossfade for switching between two or three screens or panels of similar size.
- Give each animation a label so it shows up in Android Studio's Animation Preview.

**Avoid**

- Animating long text that changes every frame, such as a timer: the cost grows with the content.
- Skipping the targetState parameter inside the lambda: read the lambda's value, not the outer state, or the old content jumps.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **AnimatedContent counter**<br>transitionSpec picks the slide direction. | <img src="screenshots/animated-content-counter.png" width="240" alt="Animated content changes, AnimatedContent counter"> | <img src="screenshots/animated-content-counter-dark.png" width="240" alt="Animated content changes, AnimatedContent counter"> | [`AnimatedCounterSample`](Animation.kt#L130-L159) |
| **Crossfade**<br>Simple fade between two panels. | <img src="screenshots/animated-content-crossfade.png" width="240" alt="Animated content changes, Crossfade"> | <img src="screenshots/animated-content-crossfade-dark.png" width="240" alt="Animated content changes, Crossfade"> | [`CrossfadeSample`](Animation.kt#L161-L182) |

Official guide: [Animated content changes](https://developer.android.com/develop/ui/compose/animation/composables-modifiers)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
