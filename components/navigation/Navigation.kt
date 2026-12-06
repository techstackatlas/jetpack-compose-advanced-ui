package com.techstackatlas.composeui.components.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun SmallTopAppBarSample() {
    Scaffold(
        modifier = Modifier.height(200.dp),
        topBar = { TopAppBar(title = { Text("Inbox") }) },
    ) { padding ->
        Text("12 unread messages", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun CenterAlignedTopAppBarSample() {
    Scaffold(
        modifier = Modifier.height(200.dp),
        topBar = { CenterAlignedTopAppBar(title = { Text("Discover") }) },
    ) { padding ->
        Text("Picked for you today", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun TopAppBarActionsSample() {
    Scaffold(
        modifier = Modifier.height(200.dp),
        topBar = {
            TopAppBar(
                title = { Text("Trip to Lisbon", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = { /* Go back */ }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Share the trip */ }) {
                        Icon(Icons.Filled.Share, contentDescription = "Share")
                    }
                    IconButton(onClick = { /* Open more options */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More options")
                    }
                },
            )
        },
    ) { padding ->
        Text("5 days, 3 places to see", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun MediumTopAppBarSample() {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier.height(320.dp).nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text("Recipes") },
                navigationIcon = {
                    IconButton(onClick = { /* Open the menu */ }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(listOf("Pasta", "Pancakes", "Ramen", "Falafel", "Curry", "Tacos", "Risotto", "Salad")) {
                ListItem(headlineContent = { Text(it) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun LargeTopAppBarSample() {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier.height(320.dp).nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { LargeTopAppBar(title = { Text("Library") }, scrollBehavior = scrollBehavior) },
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(listOf("Novels", "Comics", "Poetry", "History", "Science", "Travel", "Cooking", "Art")) {
                ListItem(headlineContent = { Text(it) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BadgedNavigationBarSample() {
    var selected by remember { mutableIntStateOf(0) }
    val labels = listOf("Home", "Inbox", "Profile")
    val icons = listOf(Icons.Filled.Home, Icons.Filled.Inbox, Icons.Filled.Person)
    Column(Modifier.height(200.dp)) {
        Box(Modifier.weight(1f))
        NavigationBar {
            labels.forEachIndexed { index, label ->
                NavigationBarItem(
                    selected = selected == index,
                    onClick = { selected = index },
                    icon = {
                        BadgedBox(badge = { if (index == 1) Badge { Text("3") } }) {
                            Icon(icons[index], contentDescription = label)
                        }
                    },
                    label = { Text(label) },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationRailSample() {
    var selected by remember { mutableIntStateOf(0) }
    val labels = listOf("Home", "Search", "Saved", "Settings")
    val icons = listOf(Icons.Filled.Home, Icons.Filled.Search, Icons.Filled.Favorite, Icons.Filled.Settings)
    NavigationRail(modifier = Modifier.height(320.dp)) {
        labels.forEachIndexed { index, label ->
            NavigationRailItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icons[index], contentDescription = null) },
                label = { Text(label) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrimaryTabsSample() {
    var selected by remember { mutableIntStateOf(0) }
    val titles = listOf("Photos", "Albums", "Shared")
    Column {
        PrimaryTabRow(selectedTabIndex = selected) {
            titles.forEachIndexed { index, title ->
                Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
            }
        }
        Text("Showing ${titles[selected].lowercase()}", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun SecondaryTabsSample() {
    var selected by remember { mutableIntStateOf(0) }
    val titles = listOf("Overview", "Specs", "Reviews")
    Column {
        SecondaryTabRow(selectedTabIndex = selected) {
            titles.forEachIndexed { index, title ->
                Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
            }
        }
        Text("Showing ${titles[selected].lowercase()}", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ScrollableTabsSample() {
    var selected by remember { mutableIntStateOf(0) }
    val titles = listOf("Trending", "Music", "Gaming", "News", "Sports", "Learning", "Fashion")
    PrimaryScrollableTabRow(selectedTabIndex = selected, edgePadding = 16.dp) {
        titles.forEachIndexed { index, title ->
            Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PermanentDrawerSample() {
    var selected by remember { mutableIntStateOf(0) }
    val labels = listOf("Inbox", "Starred", "Sent", "Settings")
    val icons = listOf(Icons.Filled.Inbox, Icons.Filled.Star, Icons.Filled.Send, Icons.Filled.Settings)
    Box(Modifier.height(320.dp)) {
        PermanentDrawerSheet(Modifier.width(240.dp)) {
            Text("Mail", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(24.dp))
            labels.forEachIndexed { index, label ->
                NavigationDrawerItem(
                    label = { Text(label) },
                    icon = { Icon(icons[index], contentDescription = null) },
                    selected = selected == index,
                    onClick = { selected = index },
                    modifier = Modifier.padding(horizontal = 12.dp),
                )
            }
        }
    }
}
