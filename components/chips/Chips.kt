package com.techstackatlas.composeui.components.chips

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Event
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun AssistChipSample() {
    AssistChip(
        onClick = { /* Add the event to the calendar */ },
        label = { Text("Add to calendar") },
        leadingIcon = {
            Icon(Icons.Filled.Event, contentDescription = null, modifier = Modifier.size(AssistChipDefaults.IconSize))
        },
    )
}

@Preview(showBackground = true)
@Composable
fun FilterChipsSample() {
    val filters = listOf("Vegan", "Gluten free", "Quick")
    var selected by remember { mutableStateOf(setOf("Vegan")) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        filters.forEach { filter ->
            val isSelected = filter in selected
            FilterChip(
                selected = isSelected,
                onClick = { selected = if (isSelected) selected - filter else selected + filter },
                label = { Text(filter) },
                leadingIcon = if (isSelected) {
                    { Icon(Icons.Filled.Done, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
                } else null,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InputChipsSample() {
    var tags by remember { mutableStateOf(listOf("Android", "Compose")) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        tags.forEach { tag ->
            InputChip(
                selected = false,
                onClick = { tags = tags - tag },
                label = { Text(tag) },
                trailingIcon = {
                    Icon(Icons.Filled.Close, contentDescription = "Remove $tag", modifier = Modifier.size(InputChipDefaults.IconSize))
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuggestionChipsSample() {
    val replies = listOf("Sounds good", "Running late", "Thanks!")
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        replies.forEach { reply ->
            SuggestionChip(onClick = { /* Send the reply */ }, label = { Text(reply) })
        }
    }
}
