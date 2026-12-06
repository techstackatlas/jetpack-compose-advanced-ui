package com.techstackatlas.composeui.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun FilledButtonSample() {
    Button(onClick = { /* Save the form */ }) {
        Text("Save changes")
    }
}

@Preview(showBackground = true)
@Composable
fun TonalButtonSample() {
    FilledTonalButton(onClick = { /* Add to the playlist */ }) {
        Text("Add to playlist")
    }
}

@Preview(showBackground = true)
@Composable
fun OutlinedButtonSample() {
    OutlinedButton(onClick = { /* Go back without saving */ }) {
        Text("Cancel")
    }
}

@Preview(showBackground = true)
@Composable
fun TextButtonSample() {
    TextButton(onClick = { /* Open the help page */ }) {
        Text("Learn more")
    }
}

@Preview(showBackground = true)
@Composable
fun ElevatedButtonSample() {
    ElevatedButton(onClick = { /* Show more results */ }) {
        Text("Load more")
    }
}

@Preview(showBackground = true)
@Composable
fun IconLabelButtonSample() {
    Button(
        onClick = { /* Send the message */ },
        contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
    ) {
        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
        Spacer(Modifier.width(ButtonDefaults.IconSpacing))
        Text("Send")
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingButtonSample() {
    var loading by remember { mutableStateOf(true) }
    Button(onClick = { loading = true }, enabled = !loading) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.width(ButtonDefaults.IconSpacing))
            Text("Signing in…")
        } else {
            Text("Sign in")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FabSample() {
    FloatingActionButton(onClick = { /* Create a note */ }) {
        Icon(Icons.Filled.Add, contentDescription = "New note")
    }
}

@Preview(showBackground = true)
@Composable
fun FabSizesSample() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        SmallFloatingActionButton(onClick = { }) { Icon(Icons.Filled.Add, contentDescription = "Small") }
        FloatingActionButton(onClick = { }) { Icon(Icons.Filled.Add, contentDescription = "Regular") }
        LargeFloatingActionButton(onClick = { }) { Icon(Icons.Filled.Add, contentDescription = "Large") }
    }
}

@Preview(showBackground = true)
@Composable
fun ExtendedFabSample() {
    ExtendedFloatingActionButton(
        onClick = { /* Write a new post */ },
        icon = { Icon(Icons.Filled.Edit, contentDescription = null) },
        text = { Text("Compose") },
    )
}

@Preview(showBackground = true)
@Composable
fun IconButtonsSample() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        IconButton(onClick = { /* Open settings */ }) {
            Icon(Icons.Filled.Settings, contentDescription = "Settings")
        }
        FilledIconButton(onClick = { /* Edit */ }) {
            Icon(Icons.Filled.Edit, contentDescription = "Edit")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ToggleIconButtonSample() {
    var liked by remember { mutableStateOf(true) }
    IconToggleButton(checked = liked, onCheckedChange = { liked = it }) {
        Icon(
            imageVector = if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = if (liked) "Remove from favourites" else "Add to favourites",
            tint = if (liked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SegmentedButtonSample() {
    val options = listOf("Day", "Week", "Month")
    var selected by remember { mutableIntStateOf(1) }
    SingleChoiceSegmentedButtonRow {
        options.forEachIndexed { index, label ->
            SegmentedButton(
                selected = index == selected,
                onClick = { selected = index },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
            ) {
                Text(label)
            }
        }
    }
}
