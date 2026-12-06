# Dialogs and sheets in Jetpack Compose

Alert and custom dialogs, bottom sheets, and date and time pickers.

## Alert dialog

**Ask for a decision that blocks the screen.** An alert dialog interrupts the flow to confirm a choice or report something that needs attention. It has a title, a short message and one or two buttons.

**When to use**

- Confirm before something that is hard to undo (Delete 12 photos?).
- Add an icon when it helps people recognise the kind of question.
- For a destructive confirm, colour the confirm button with the error colour and name the action in it.

**Avoid**

- Information that is not a decision: use a snackbar.
- Buttons labelled OK and Cancel; say what happens (Discard, Keep editing).
- Dialogs that open without a user action.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Basic**<br>Title, message and two text buttons. | <img src="screenshots/alert-dialog-basic.png" width="240" alt="Alert dialog, Basic"> | <img src="screenshots/alert-dialog-basic-dark.png" width="240" alt="Alert dialog, Basic"> | [`BasicAlertDialogSample`](Dialogs.kt#L48-L61) |
| **With icon**<br>The icon sits above the centred title. | <img src="screenshots/alert-dialog-icon.png" width="240" alt="Alert dialog, With icon"> | <img src="screenshots/alert-dialog-icon-dark.png" width="240" alt="Alert dialog, With icon"> | [`IconAlertDialogSample`](Dialogs.kt#L63-L77) |
| **Destructive confirm**<br>An error coloured button for an action that can't be undone. | <img src="screenshots/alert-dialog-destructive.png" width="240" alt="Alert dialog, Destructive confirm"> | <img src="screenshots/alert-dialog-destructive-dark.png" width="240" alt="Alert dialog, Destructive confirm"> | [`DestructiveDialogSample`](Dialogs.kt#L79-L102) |

Official guide: [Alert dialog](https://developer.android.com/develop/ui/compose/components/dialog)

## Custom dialog

**Your own content inside a dialog window.** Dialog gives you the window, scrim and dismiss handling and leaves the content to you. Use a Surface with the large corner shape to match Material dialogs.

**When to use**

- A short form of one or two fields (name a playlist).
- Content that AlertDialog's title, text and buttons slots cannot express.

**Avoid**

- Long forms: use a full screen so the keyboard has room.
- Nesting dialogs on top of each other.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Form**<br>Disable the confirm button while the field is blank. | <img src="screenshots/custom-dialog-form.png" width="240" alt="Custom dialog, Form"> | <img src="screenshots/custom-dialog-form-dark.png" width="240" alt="Custom dialog, Form"> | [`FormDialogSample`](Dialogs.kt#L104-L129) |

Official guide: [Custom dialog](https://developer.android.com/develop/ui/compose/components/dialog)

## Modal bottom sheet

**Actions or details that slide up from the bottom.** A modal bottom sheet shows extra choices or content over the screen and is easy to reach with a thumb. People close it by swiping down or tapping outside.

**When to use**

- A list of actions for one item (Share, Copy link, Download).
- Secondary content or a short flow that should not leave the current screen.

**Avoid**

- Critical decisions: use an alert dialog.
- Persistent content next to the main one: use a standard bottom sheet or a side panel.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Actions**<br>ListItem rows; skipPartiallyExpanded opens it at full height. | <img src="screenshots/bottom-sheet-actions.png" width="240" alt="Modal bottom sheet, Actions"> | <img src="screenshots/bottom-sheet-actions-dark.png" width="240" alt="Modal bottom sheet, Actions"> | [`ActionsBottomSheetSample`](Dialogs.kt#L131-L160) |

Official guide: [Modal bottom sheet](https://developer.android.com/develop/ui/compose/components/bottom-sheets)

## Date picker

**Choose a date from a calendar.** A date picker lets people pick a day from a calendar. Show it in a DatePickerDialog, or inline when the date is the main thing on the screen. Its state stores the date as UTC milliseconds.

**When to use**

- A dialog for a date field in a form (birthday, due date).
- Inline for booking screens where choosing the date is the whole task.

**Avoid**

- Dates far in the past or future, such as birth years: a text field is quicker.
- Keeping dates as local midnight milliseconds: the picker uses UTC.

| Variant | Light | Dark | Code |
|---|---|---|---|
| **Dialog**<br>Starts on a fixed date; read state.selectedDateMillis on OK. | <img src="screenshots/date-picker-dialog.png" width="240" alt="Date picker, Dialog"> | <img src="screenshots/date-picker-dialog-dark.png" width="240" alt="Date picker, Dialog"> | [`DatePickerDialogSample`](Dialogs.kt#L162-L182) |
| **Inline**<br>No title, headline or mode toggle keeps it compact. | <img src="screenshots/date-picker-inline.png" width="240" alt="Date picker, Inline"> | <img src="screenshots/date-picker-inline-dark.png" width="240" alt="Date picker, Inline"> | [`InlineDatePickerSample`](Dialogs.kt#L184-L191) |

Official guide: [Date picker](https://developer.android.com/develop/ui/compose/components/datepickers)

## Time picker

**Choose a time on a clock face.** A time picker selects an hour and minute on a dial, with a keyboard input mode for people who prefer typing. Material 3 has no ready dialog for it in stable APIs, so you wrap TimePicker in a Dialog.

**When to use**

- Alarms, reminders and appointments.
- is24Hour = true to follow the device setting for 24 hour clocks.

**Avoid**

- Exact times where a few presets would do (Morning, Evening).

| Variant | Light | Dark | Code |
|---|---|---|---|
| **In a dialog**<br>Read state.hour and state.minute on OK. | <img src="screenshots/time-picker-dialog.png" width="240" alt="Time picker, In a dialog"> | <img src="screenshots/time-picker-dialog-dark.png" width="240" alt="Time picker, In a dialog"> | [`TimePickerDialogSample`](Dialogs.kt#L193-L218) |

Official guide: [Time picker](https://developer.android.com/develop/ui/compose/components/time-pickers)

Learn it step by step in **[Learn Kotlin App Development](https://play.google.com/store/apps/details?id=com.androidappdevelopment.learnandroidstudio)**.
