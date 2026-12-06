package com.techstackatlas.composeui.components.feedback

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun LinearProgressSample() {
    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Uploading photo… 60%", style = MaterialTheme.typography.bodyMedium)
        LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.fillMaxWidth())
    }
}

@Preview(showBackground = true)
@Composable
fun IndeterminateLinearProgressSample() {
    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Checking for updates…", style = MaterialTheme.typography.bodyMedium)
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
    }
}

@Preview(showBackground = true)
@Composable
fun CircularProgressSample() {
    Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        CircularProgressIndicator(progress = { 0.75f })
        Text("Downloaded 75%", style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun IndeterminateCircularProgressSample() {
    Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        CircularProgressIndicator()
        Text("Loading your feed…", style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun SnackbarSample() {
    Snackbar(modifier = Modifier.padding(16.dp)) {
        Text("Message sent")
    }
}

@Preview(showBackground = true)
@Composable
fun SnackbarActionSample() {
    Snackbar(
        modifier = Modifier.padding(16.dp),
        action = {
            TextButton(onClick = { /* Restore the deleted photo */ }) { Text("Undo") }
        },
    ) {
        Text("Photo deleted")
    }
}

@Preview(showBackground = true)
@Composable
fun BadgeSample() {
    Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
        BadgedBox(badge = { Badge() }) {
            Icon(Icons.Filled.Notifications, contentDescription = "Notifications, new")
        }
        BadgedBox(badge = { Badge { Text("8") } }) {
            Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart, 8 items")
        }
        BadgedBox(badge = { Badge { Text("99+") } }) {
            Icon(Icons.Filled.Inbox, contentDescription = "Inbox, over 99 messages")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyStateSample() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            Icons.Filled.Inbox,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text("No messages yet", style = MaterialTheme.typography.titleMedium)
        Text(
            "When someone writes to you, the message shows up here.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        OutlinedButton(onClick = { /* Start a new conversation */ }) { Text("Write a message") }
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorStateSample() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            Icons.Filled.CloudOff,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.error,
        )
        Text("You're offline", style = MaterialTheme.typography.titleMedium)
        Text(
            "Check your connection and try again.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Button(onClick = { /* Retry the request */ }) { Text("Try again") }
    }
}
