# Selection controls in Jetpack Compose

Checkboxes, radio buttons, switches and sliders for choosing values.

## Checkbox

**Pick any number of options.** A checkbox lets people select one or more items from a list, or turn a single option on or off that takes effect after they submit. A tri-state checkbox shows a parent whose children are partly selected.

**When to use**

- Several independent options (toppings, filters).
- A single agreement that must be ticked before continuing.
- A parent checkbox that selects all children, using TriStateCheckbox.

**Avoid**

- Settings that apply instantly: use a switch.
- Options where only one choice is valid: use radio buttons.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Basic**<br>A bare checkbox; always pair it with a label. | <img src="screenshots/checkbox-basic.png" width="240" alt="Checkbox, Basic"> | <img src="screenshots/checkbox-basic-dark.png" width="240" alt="Checkbox, Basic"> | [`CheckboxSample`](Selection.kt#L41-L46) |
| **With label**<br>Make the whole row toggleable for a larger touch target. | <img src="screenshots/checkbox-labeled.png" width="240" alt="Checkbox, With label"> | <img src="screenshots/checkbox-labeled-dark.png" width="240" alt="Checkbox, With label"> | [`LabeledCheckboxSample`](Selection.kt#L48-L63) |
| **Tri-state parent**<br>The parent is indeterminate while only some children are on. | <img src="screenshots/checkbox-tri-state.png" width="240" alt="Checkbox, Tri-state parent"> | <img src="screenshots/checkbox-tri-state-dark.png" width="240" alt="Checkbox, Tri-state parent"> | [`TriStateCheckboxSample`](Selection.kt#L65-L95) |

Official guide: [Checkbox](https://developer.android.com/develop/ui/compose/components/checkbox)

## Radio button

**Pick exactly one option.** Radio buttons show all options of a short list and let people choose exactly one. Selecting one clears the others.

**When to use**

- Two to five mutually exclusive options that people should compare (shipping speed).
- A choice made in a form and applied on submit.

**Avoid**

- More than about six options: use an exposed dropdown menu.
- A group with nothing selected by default when a sensible default exists.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Group**<br>selectableGroup plus a selectable row for each option. | <img src="screenshots/radio-button-group.png" width="240" alt="Radio button, Group"> | <img src="screenshots/radio-button-group-dark.png" width="240" alt="Radio button, Group"> | [`RadioGroupSample`](Selection.kt#L97-L117) |

Official guide: [Radio button](https://developer.android.com/develop/ui/compose/components/radio-button)

## Switch

**Turn one setting on or off.** A switch toggles a single setting and the change applies immediately. The label says what it controls, and the position says its state.

**When to use**

- Settings that take effect at once (notifications, dark mode).
- An icon in the thumb when it makes the state clearer.

**Avoid**

- Choices that need a Save button: use a checkbox.
- Labels that describe the action instead of the setting ("Turn on").

| Variant | Light | Dark | Code |
|---|---|---|---|
| **With label**<br>Label on the left, switch on the right. | <img src="screenshots/switch-basic.png" width="240" alt="Switch, With label"> | <img src="screenshots/switch-basic-dark.png" width="240" alt="Switch, With label"> | [`SwitchSample`](Selection.kt#L119-L131) |
| **Icon thumb**<br>thumbContent draws a check or a cross. | <img src="screenshots/switch-icon.png" width="240" alt="Switch, Icon thumb"> | <img src="screenshots/switch-icon-dark.png" width="240" alt="Switch, Icon thumb"> | [`IconSwitchSample`](Selection.kt#L133-L148) |

Official guide: [Switch](https://developer.android.com/develop/ui/compose/components/switch)

## Slider

**Choose a value from a range.** A slider picks a number by dragging along a track. It suits values where the exact number matters less than the position: volume, brightness, price range.

**When to use**

- Continuous values where small changes are fine (volume).
- Stepped sliders with steps when only a few values make sense (text size).
- RangeSlider when people choose a minimum and a maximum (price filter).

**Avoid**

- Values people must type exactly: use a text field.
- Sliders near the screen edge, where they clash with system gestures.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Continuous**<br>Show the current value in a label. | <img src="screenshots/slider-continuous.png" width="240" alt="Slider, Continuous"> | <img src="screenshots/slider-continuous-dark.png" width="240" alt="Slider, Continuous"> | [`SliderSample`](Selection.kt#L150-L158) |
| **Stepped**<br>steps = 5 gives six stops with tick marks. | <img src="screenshots/slider-stepped.png" width="240" alt="Slider, Stepped"> | <img src="screenshots/slider-stepped-dark.png" width="240" alt="Slider, Stepped"> | [`SteppedSliderSample`](Selection.kt#L160-L173) |
| **Range**<br>Two thumbs for a minimum and a maximum. | <img src="screenshots/slider-range.png" width="240" alt="Slider, Range"> | <img src="screenshots/slider-range-dark.png" width="240" alt="Slider, Range"> | [`RangeSliderSample`](Selection.kt#L175-L188) |

Official guide: [Slider](https://developer.android.com/develop/ui/compose/components/slider)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
