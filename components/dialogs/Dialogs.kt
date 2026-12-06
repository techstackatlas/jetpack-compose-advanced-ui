package com.techstackatlas.composeui.components.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Preview(showBackground = true)
@Composable
fun BasicAlertDialogSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("Discard draft?") },
            text = { Text("Your draft will be deleted and can't be recovered.") },
            confirmButton = { TextButton(onClick = { open = false }) { Text("Discard") } },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Keep editing") } },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun IconAlertDialogSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            icon = { Icon(Icons.Filled.Wifi, contentDescription = null) },
            title = { Text("Turn on Wi-Fi?") },
            text = { Text("Wi-Fi is off. Turn it on to download over a home network.") },
            confirmButton = { TextButton(onClick = { open = false }) { Text("Turn on") } },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Not now") } },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DestructiveDialogSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            icon = { Icon(Icons.Filled.Delete, contentDescription = null) },
            title = { Text("Delete 12 photos?") },
            text = { Text("They will be removed from all your devices. This can't be undone.") },
            confirmButton = {
                Button(
                    onClick = { open = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                ) { Text("Delete") }
            },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Cancel") } },
            iconContentColor = MaterialTheme.colorScheme.error,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FormDialogSample() {
    var open by remember { mutableStateOf(true) }
    var name by remember { mutableStateOf("Weekend trip") }
    if (open) {
        Dialog(onDismissRequest = { open = false }) {
            Surface(shape = RoundedCornerShape(28.dp), tonalElevation = 6.dp) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("New playlist", style = MaterialTheme.typography.headlineSmall)
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Playlist name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = { open = false }) { Text("Cancel") }
                        TextButton(onClick = { open = false }, enabled = name.isNotBlank()) { Text("Create") }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ActionsBottomSheetSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        ModalBottomSheet(
            onDismissRequest = { open = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        ) {
            Column(Modifier.padding(bottom = 24.dp)) {
                ListItem(
                    headlineContent = { Text("Share link") },
                    leadingContent = { Icon(Icons.Filled.Share, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
                ListItem(
                    headlineContent = { Text("Copy link") },
                    leadingContent = { Icon(Icons.Filled.Link, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
                ListItem(
                    headlineContent = { Text("Download") },
                    leadingContent = { Icon(Icons.Filled.Download, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun DatePickerDialogSample() {
    var open by remember { mutableStateOf(true) }
    val march14 = 1773446400000L // 14 March 2026, UTC: date pickers work in UTC milliseconds
    val state = rememberDatePickerState(initialSelectedDateMillis = march14)
    if (open) {
        DatePickerDialog(
            onDismissRequest = { open = false },
            confirmButton = {
                TextButton(onClick = { open = false }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { open = false }) { Text("Cancel") }
            },
        ) {
            DatePicker(state = state)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun InlineDatePickerSample() {
    val march14 = 1773446400000L // 14 March 2026, UTC: date pickers work in UTC milliseconds
    val state = rememberDatePickerState(initialSelectedDateMillis = march14, initialDisplayedMonthMillis = march14)
    DatePicker(state = state, title = null, headline = null, showModeToggle = false)
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun TimePickerDialogSample() {
    var open by remember { mutableStateOf(true) }
    val state = rememberTimePickerState(initialHour = 9, initialMinute = 30, is24Hour = true)
    if (open) {
        Dialog(onDismissRequest = { open = false }) {
            Surface(shape = RoundedCornerShape(28.dp), tonalElevation = 6.dp) {
                Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "Select time",
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                    )
                    TimePicker(state = state)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = { open = false }) { Text("Cancel") }
                        TextButton(onClick = { open = false }) { Text("OK") }
                    }
                }
            }
        }
    }
}
