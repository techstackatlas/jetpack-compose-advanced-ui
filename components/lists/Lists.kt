package com.techstackatlas.composeui.components.lists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun OneLineListItemSample() {
    ListItem(
        headlineContent = { Text("Documents") },
        leadingContent = { Icon(Icons.Filled.Folder, contentDescription = null) },
        trailingContent = { Text("24 files", style = MaterialTheme.typography.labelSmall) },
    )
}

@Preview(showBackground = true)
@Composable
fun TwoLineListItemSample() {
    ListItem(
        headlineContent = { Text("Maria Lopez") },
        supportingContent = { Text("Last seen today at 09:41") },
        leadingContent = {
            Icon(
                Icons.Filled.Person,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(50))
                    .padding(8.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        },
        trailingContent = { Icon(Icons.Filled.MoreVert, contentDescription = "More options") },
    )
}

@Preview(showBackground = true)
@Composable
fun ThreeLineListItemSample() {
    ListItem(
        overlineContent = { Text("Inbox") },
        headlineContent = { Text("Your order has shipped") },
        supportingContent = {
            Text("Track the parcel with the number in this email. Delivery is expected on Friday.", maxLines = 2)
        },
        leadingContent = { Icon(Icons.Filled.Photo, contentDescription = null) },
        trailingContent = { Text("10:24", style = MaterialTheme.typography.labelSmall) },
    )
}

@Preview(showBackground = true)
@Composable
fun SwitchListItemSample() {
    var enabled by remember { mutableStateOf(true) }
    ListItem(
        headlineContent = { Text("Wi-Fi") },
        supportingContent = { Text("Connected to HomeNetwork") },
        leadingContent = { Icon(Icons.Filled.Wifi, contentDescription = null) },
        trailingContent = { Switch(checked = enabled, onCheckedChange = { enabled = it }) },
        modifier = Modifier.clickable { enabled = !enabled },
    )
}

@Preview(showBackground = true)
@Composable
fun StickyHeaderListSample() {
    val contacts = mapOf(
        "A" to listOf("Ada", "Alex", "Amir"),
        "B" to listOf("Bea", "Ben", "Bruno"),
        "C" to listOf("Carla", "Chen", "Chloe"),
    )
    LazyColumn(Modifier.fillMaxWidth().height(300.dp)) {
        contacts.forEach { (letter, names) ->
            stickyHeader {
                Text(
                    text = letter,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                )
            }
            items(names) { name -> ListItem(headlineContent = { Text(name) }) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectableListSample() {
    val files = listOf("Budget.xlsx", "Notes.txt", "Photo.jpg", "Report.pdf")
    var selected by remember { mutableStateOf(setOf("Notes.txt")) }
    Column {
        files.forEachIndexed { index, file ->
            val isSelected = file in selected
            ListItem(
                headlineContent = { Text(file) },
                leadingContent = { Checkbox(checked = isSelected, onCheckedChange = null) },
                colors = ListItemDefaults.colors(
                    containerColor = if (isSelected) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                ),
                modifier = Modifier.clickable {
                    selected = if (isSelected) selected - file else selected + file
                },
            )
            if (index < files.lastIndex) HorizontalDivider()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PhotoGridSample() {
    val albums = listOf("Beach", "City", "Family", "Hiking", "Food", "Pets")
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxWidth().height(220.dp),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(albums) { album ->
            Box(
                modifier = Modifier
                    .height(96.dp)
                    .background(MaterialTheme.colorScheme.tertiaryContainer, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(album, color = MaterialTheme.colorScheme.onTertiaryContainer)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardCarouselSample() {
    val trips = listOf("Rome", "Kyoto", "Oslo", "Lima", "Cairo")
    LazyRow(
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(trips) { city ->
            Card(Modifier.width(140.dp).height(100.dp)) {
                Box(Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.BottomStart) {
                    Text(city, style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun SwipeToDismissSample() {
    val state = rememberSwipeToDismissBoxState()
    SwipeToDismissBox(
        state = state,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.errorContainer)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterEnd,
            ) {
                Icon(
                    Icons.Filled.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.onErrorContainer,
                )
            }
        },
    ) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            ListItem(
                headlineContent = { Text("Team standup") },
                supportingContent = { Text("Swipe left to delete") },
            )
        }
    }
}
