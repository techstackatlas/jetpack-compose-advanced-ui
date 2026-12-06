# Custom UI in Jetpack Compose

Canvas drawing, custom layouts and draw modifiers.

## Canvas drawing

**Charts and rings drawn by hand.** Canvas gives you a DrawScope to draw shapes, arcs and paths in pixels. It suits small custom visuals such as progress rings and charts that no ready-made component covers.

**When to use**

- drawArc for progress rings and gauges.
- drawRoundRect in a loop for simple bar charts from a fixed list.
- Read theme colours outside the Canvas lambda, then use them inside.

**Avoid**

- Allocating objects or reading changing state inside the draw lambda on every frame when you can compute them once.
- Complex interactive charts: use a charting library instead of rebuilding it.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Donut progress**<br>Two drawArc calls: the track and the progress. | <img src="screenshots/canvas-donut.png" width="240" alt="Canvas drawing, Donut progress"> | <img src="screenshots/canvas-donut-dark.png" width="240" alt="Canvas drawing, Donut progress"> | [`DonutProgressSample`](CustomUi.kt#L38-L54) |
| **Bar chart**<br>Bars scale to the largest value; the best day is highlighted. | <img src="screenshots/canvas-bars.png" width="240" alt="Canvas drawing, Bar chart"> | <img src="screenshots/canvas-bars-dark.png" width="240" alt="Canvas drawing, Bar chart"> | [`BarChartSample`](CustomUi.kt#L56-L83) |

Official guide: [Canvas drawing](https://developer.android.com/develop/ui/compose/graphics/draw/overview)

## Custom layout

**Write your own measuring and placing.** Layout lets you measure children and place them yourself. Use it when Row, Column and Box can't express the arrangement, such as chips that wrap onto new lines.

**When to use**

- Wrapping tags and chips (on recent Compose versions FlowRow does this for you; Layout shows how).
- Staggered or radial arrangements that need exact positions.

**Avoid**

- Measuring a child more than once: Compose throws an exception.
- Writing your own layout when FlowRow, LazyVerticalStaggeredGrid or ConstraintLayout already fit.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Flow layout**<br>Measure each chip once, wrap when the row is full. | <img src="screenshots/custom-layout-flow.png" width="240" alt="Custom layout, Flow layout"> | <img src="screenshots/custom-layout-flow-dark.png" width="240" alt="Custom layout, Flow layout"> | [`FlowLayoutSample`](CustomUi.kt#L85-L113) |

Official guide: [Custom layout](https://developer.android.com/develop/ui/compose/layouts/custom)

## Draw modifiers and effects

**Gradients, borders and shadows.** drawBehind and graphicsLayer change how a composable looks without changing its layout: custom borders, shadows, rotation, and brush-filled text.

**When to use**

- drawBehind for backgrounds and borders that Modifier.border can't draw, like a sweep gradient.
- graphicsLayer for shadow, rotation, alpha and scale, which run on the render thread without recomposition or relayout.
- TextStyle(brush = …) for gradient headings.

**Avoid**

- Animating width, height or padding when scale or translation in graphicsLayer would do: those relayout every frame.
- Heavy shadows on many list items: they are expensive to render.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Gradient border**<br>drawBehind with a sweep gradient stroke. | <img src="screenshots/draw-effects-gradient-border.png" width="240" alt="Draw modifiers and effects, Gradient border"> | <img src="screenshots/draw-effects-gradient-border-dark.png" width="240" alt="Draw modifiers and effects, Gradient border"> | [`GradientBorderSample`](CustomUi.kt#L115-L136) |
| **Shadowed card**<br>graphicsLayer sets shadow, shape and a slight tilt. | <img src="screenshots/draw-effects-shadow-card.png" width="240" alt="Draw modifiers and effects, Shadowed card"> | <img src="screenshots/draw-effects-shadow-card-dark.png" width="240" alt="Draw modifiers and effects, Shadowed card"> | [`ShadowedCardSample`](CustomUi.kt#L138-L158) |
| **Gradient text**<br>A Brush in TextStyle paints the glyphs. | <img src="screenshots/draw-effects-gradient-text.png" width="240" alt="Draw modifiers and effects, Gradient text"> | <img src="screenshots/draw-effects-gradient-text-dark.png" width="240" alt="Draw modifiers and effects, Gradient text"> | [`GradientTextSample`](CustomUi.kt#L160-L169) |

Official guide: [Draw modifiers and effects](https://developer.android.com/develop/ui/compose/graphics/draw/modifiers)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
