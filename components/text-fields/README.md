# Text fields in Jetpack Compose

Filled and outlined fields, password and code entry, search bars and dropdown menus.

## Text field

**Let people type a value.** A text field collects typed input: names, emails, messages. Material 3 has a filled and an outlined style; both support a label, icons, supporting text and an error state.

**When to use**

- Filled for forms on plain backgrounds; outlined when fields sit on busy or coloured surfaces.
- Supporting text for hints and character counters; isError plus a message for validation.
- Set keyboardOptions (email, number) so the right keyboard opens.
- minLines and maxLines for multi-line input such as feedback or notes.

**Avoid**

- Using the placeholder as the only label: it disappears as soon as people type.
- Showing errors before people have finished typing; validate on blur or submit.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Filled**<br>TextField: strong emphasis, good in forms. | <img src="screenshots/text-field-filled.png" width="240" alt="Text field, Filled"> | <img src="screenshots/text-field-filled-dark.png" width="240" alt="Text field, Filled"> | [`FilledTextFieldSample`](TextFields.kt#L38-L48) |
| **Outlined**<br>OutlinedTextField: lighter, works on any surface. | <img src="screenshots/text-field-outlined.png" width="240" alt="Text field, Outlined"> | <img src="screenshots/text-field-outlined-dark.png" width="240" alt="Text field, Outlined"> | [`OutlinedTextFieldSample`](TextFields.kt#L50-L60) |
| **Icons and supporting text**<br>A leading icon, a clear button and a hint below. | <img src="screenshots/text-field-icons.png" width="240" alt="Text field, Icons and supporting text"> | <img src="screenshots/text-field-icons-dark.png" width="240" alt="Text field, Icons and supporting text"> | [`IconsTextFieldSample`](TextFields.kt#L62-L80) |
| **Error state**<br>isError turns the field red; say how to fix it. | <img src="screenshots/text-field-error.png" width="240" alt="Text field, Error state"> | <img src="screenshots/text-field-error-dark.png" width="240" alt="Text field, Error state"> | [`ErrorTextFieldSample`](TextFields.kt#L82-L95) |
| **Character counter**<br>Cap the length and show the count in supportingText. | <img src="screenshots/text-field-counter.png" width="240" alt="Text field, Character counter"> | <img src="screenshots/text-field-counter-dark.png" width="240" alt="Text field, Character counter"> | [`CounterTextFieldSample`](TextFields.kt#L97-L111) |
| **Multi-line**<br>Grows from three to five lines, then scrolls. | <img src="screenshots/text-field-multiline.png" width="240" alt="Text field, Multi-line"> | <img src="screenshots/text-field-multiline-dark.png" width="240" alt="Text field, Multi-line"> | [`MultiLineTextFieldSample`](TextFields.kt#L113-L126) |

Official guide: [Text field](https://developer.android.com/develop/ui/compose/components/text-field)

## Password and code fields

**Hide or restrict what is typed.** Secret or structured input needs a visual transformation, a matching keyboard or an input filter. A password field also lets people reveal what they typed.

**When to use**

- Passwords: PasswordVisualTransformation with a show/hide toggle in the trailing icon.
- One-time codes: a numeric keyboard and a filter that accepts digits only.

**Avoid**

- A password field without a visibility toggle: typos are hard to fix on a phone.
- Filtering input silently without supporting text that explains the format.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Password**<br>The eye icon swaps the visual transformation. | <img src="screenshots/secure-input-password.png" width="240" alt="Password and code fields, Password"> | <img src="screenshots/secure-input-password-dark.png" width="240" alt="Password and code fields, Password"> | [`PasswordTextFieldSample`](TextFields.kt#L128-L149) |
| **Verification code**<br>Digits only, six at most, numeric keyboard. | <img src="screenshots/secure-input-code.png" width="240" alt="Password and code fields, Verification code"> | <img src="screenshots/secure-input-code-dark.png" width="240" alt="Password and code fields, Verification code"> | [`CodeTextFieldSample`](TextFields.kt#L151-L163) |

Official guide: [Password and code fields](https://developer.android.com/develop/ui/compose/text/user-input)

## Search bar

**Find content by typing.** A search bar is an always visible field for searching a list or an app. The Material 3 SearchBar and DockedSearchBar expand to show suggestions or results; a styled field is a lighter alternative.

**When to use**

- DockedSearchBar on tablets and desktop-size windows; SearchBar on phones, where it fills the screen when expanded.
- A styled TextField with a search icon when results appear in the list below the field.

**Avoid**

- Hiding search behind an icon when search is the main way people use the screen.
- Searching on every key press without debouncing when each query hits the network.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Docked search bar**<br>Collapsed bar; suggestions drop down below it. | <img src="screenshots/search-bar-docked.png" width="240" alt="Search bar, Docked search bar"> | <img src="screenshots/search-bar-docked-dark.png" width="240" alt="Search bar, Docked search bar"> | [`DockedSearchBarSample`](TextFields.kt#L165-L188) |
| **Search field**<br>A rounded TextField for filtering the list below. | <img src="screenshots/search-bar-field.png" width="240" alt="Search bar, Search field"> | <img src="screenshots/search-bar-field-dark.png" width="240" alt="Search bar, Search field"> | [`SearchFieldSample`](TextFields.kt#L190-L207) |

Official guide: [Search bar](https://developer.android.com/develop/ui/compose/components/search-bar)

## Exposed dropdown menu

**Pick one value from a short list.** An exposed dropdown menu is a read-only text field that opens a menu of options. It shows the current choice and takes little space.

**When to use**

- Choosing one of four to ten options in a form (country, category).
- When radio buttons would take too much room.

**Avoid**

- Two or three options: segmented buttons or radio buttons show them all at once.
- Long lists with no search: people have to scroll; use a dialog or a screen instead.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Closed**<br>Anchor the field with menuAnchor; the menu opens on tap. | <img src="screenshots/dropdown-field-closed.png" width="240" alt="Exposed dropdown menu, Closed"> | <img src="screenshots/dropdown-field-closed-dark.png" width="240" alt="Exposed dropdown menu, Closed"> | [`ExposedDropdownSample`](TextFields.kt#L209-L234) |

Official guide: [Exposed dropdown menu](https://developer.android.com/develop/ui/compose/components/exposed-dropdown-menu)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
