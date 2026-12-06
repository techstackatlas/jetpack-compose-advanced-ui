package com.techstackatlas.composeui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techstackatlas.composeui.catalog.Sample
import com.techstackatlas.composeui.catalog.generatedSamples
import com.techstackatlas.composeui.theme.SampleTheme

/** Every sample in one list; tap one to see it running. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { SampleTheme { SampleBrowser(generatedSamples) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SampleBrowser(samples: List<Sample>) {
    var openId by rememberSaveable { mutableStateOf<String?>(null) }
    val open = samples.firstOrNull { it.id == openId }
    BackHandler(enabled = open != null) { openId = null }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(open?.let { "${it.category} · ${it.title}" } ?: "Compose UI samples") },
                navigationIcon = {
                    if (open != null) {
                        IconButton(onClick = { openId = null }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
            )
        },
    ) { padding ->
        if (open == null) {
            LazyColumn(Modifier.padding(padding)) {
                items(samples, key = { it.id }) { sample ->
                    ListItem(
                        headlineContent = { Text(sample.title) },
                        overlineContent = { Text(sample.category) },
                        modifier = Modifier.clickable { openId = sample.id },
                    )
                }
            }
        } else {
            Box(Modifier.fillMaxSize().padding(padding).padding(16.dp), contentAlignment = Alignment.TopCenter) {
                open.content()
            }
        }
    }
}
