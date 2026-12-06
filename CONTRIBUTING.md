# Adding a sample

Everything is data next to code. A category is a folder in `components/` with Kotlin files and one `catalog.toml`.

```
components/buttons/
  Buttons.kt        # the samples: public, no-argument @Composable functions, each with @Preview
  catalog.toml      # what each sample is and when to use it
  README.md         # written by tool/catalog.py: don't edit
  screenshots/      # rendered on a device by tool/catalog.py shots: don't edit
```

## catalog.toml

```toml
id = "buttons"                 # = the folder name
title = "Buttons"
icon = "smart_button"          # a Material icon name the course app knows (see below)
order = 10                     # position in the catalog
summary = "One sentence about the category."

[[components]]
id = "button"                  # unique in the category, kebab-case
title = "Button"
summary = "Six words or so"     # no full stop
purpose = "One or two sentences: what it is and what it's for."
when = ["When to use it, one sentence each.", "…"]
avoid = ["When not to, one sentence each."]           # optional
docs = "https://developer.android.com/develop/ui/compose/…"   # the official page
file = "Buttons.kt"            # where its samples are
variants = [
  { id = "filled", title = "Filled", function = "FilledButtonSample", note = "One short sentence." },
]
```

## Sample rules

- One public `@Composable fun XxxSample()` per variant, no parameters, with `@Preview(showBackground = true)` above
  it. Function names are unique across the whole repository and end in `Sample`.
- Self-contained and short (about 10 to 40 lines): the course app shows exactly this function and the imports it uses.
  Real-looking labels ("Save changes", not "Button 1"), state with `remember` when it helps.
- It is drawn in a 320 dp wide area on a phone, light and dark: keep it within that width and under about 400 dp tall;
  use `MaterialTheme.colorScheme` colours, never hard-coded ones, so dark mode works.
- Deterministic: no random values, no network, no images from the internet; end states of animations are what the
  screenshot shows.
- Experimental APIs: put `@OptIn(ExperimentalMaterial3Api::class)` (or the right one) on the function itself.
- No keys, tokens, URLs with secrets, or personal data. Ever.

`tool/compile.sh` checks the catalog and compiles; `python3 tool/catalog.py shots` renders the screenshots.

Icons the course app knows: smart_button text_fields view_list grid_view dashboard web_asset chat_bubble toggle_on
check_box tune label menu navigation view_carousel animation gesture palette image hourglass view_quilt devices layers
draw space_dashboard notifications calendar search android code terminal phone_android bug_report speed build folder
storage visibility keyboard auto_awesome checklist cloud timer shopping_bag person chat weather note music school.

## Dialogs and bottom sheets

A sample that opens its own window (`AlertDialog`, `Dialog`, `BasicAlertDialog`, `ModalBottomSheet`, date and time
picker dialogs) starts open (`remember { mutableStateOf(true) }`) and has `window = true` on its variant:

```toml
  { id = "confirm", title = "Confirm", function = "ConfirmDialogSample", note = "…", window = true },
```

The screenshot is then of that window. Menus, tooltips and other popups don't get a screenshot that way: show them
inline instead (for a menu, `DropdownMenuItem`s inside a `Surface`, or an `ExposedDropdownMenuBox` closed).
