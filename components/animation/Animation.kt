package com.techstackatlas.composeui.components.animation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun AnimatedVisibilitySample() {
    var visible by remember { mutableStateOf(true) }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Hide order summary" else "Show order summary")
        }
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically(),
        ) {
            Card(Modifier.fillMaxWidth()) {
                Text("3 items · Delivery tomorrow · Total 42.50 USD", Modifier.padding(16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExpandableTextSample() {
    var expanded by remember { mutableStateOf(false) }
    Column(Modifier.animateContentSize().padding(16.dp)) {
        Text(
            text = "Compose redraws only what changed, so a card can grow to fit its text and the " +
                "layout below it follows smoothly without any manual height maths.",
            maxLines = if (expanded) Int.MAX_VALUE else 2,
            overflow = TextOverflow.Ellipsis,
        )
        TextButton(onClick = { expanded = !expanded }) {
            Text(if (expanded) "Show less" else "Read more")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnimateAsStateToggleSample() {
    var selected by remember { mutableStateOf(true) }
    val size by animateDpAsState(if (selected) 96.dp else 56.dp, label = "size")
    val color by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        label = "color",
    )
    Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(96.dp), contentAlignment = Alignment.Center) {
            Box(
                Modifier
                    .size(size)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color)
                    .clickable { selected = !selected },
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.Star, contentDescription = "Favourite", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
        Text("Tap to ${if (selected) "shrink" else "grow"}", style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun AnimatedCounterSample() {
    var count by remember { mutableIntStateOf(3) }
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        FilledTonalIconButton(onClick = { count-- }, enabled = count > 0) {
            Icon(Icons.Filled.Remove, contentDescription = "Remove one")
        }
        AnimatedContent(
            targetState = count,
            transitionSpec = {
                if (targetState > initialState) {
                    (slideInVertically { it } + fadeIn()) togetherWith (slideOutVertically { -it } + fadeOut())
                } else {
                    (slideInVertically { -it } + fadeIn()) togetherWith (slideOutVertically { it } + fadeOut())
                }
            },
            label = "count",
        ) { value ->
            Text("$value", style = MaterialTheme.typography.displayMedium)
        }
        FilledIconButton(onClick = { count++ }) {
            Icon(Icons.Filled.Add, contentDescription = "Add one")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CrossfadeSample() {
    val titles = listOf("Photos", "Map")
    val icons = listOf(Icons.Filled.Photo, Icons.Filled.Map)
    var selected by remember { mutableIntStateOf(0) }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            titles.forEachIndexed { index, title ->
                FilterChip(selected = selected == index, onClick = { selected = index }, label = { Text(title) })
            }
        }
        Crossfade(targetState = selected, label = "tab") { index ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(icons[index], contentDescription = null, Modifier.size(32.dp))
                    Text("  Trip ${titles[index].lowercase()}", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectableCardTransitionSample() {
    var selected by remember { mutableStateOf(true) }
    val transition = updateTransition(targetState = selected, label = "card")
    val border by transition.animateColor(label = "border") {
        if (it) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
    }
    val elevation by transition.animateDp(label = "elevation") { if (it) 8.dp else 1.dp }
    val scale by transition.animateFloat(label = "scale") { if (it) 1f else 0.95f }
    Card(
        onClick = { selected = !selected },
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .graphicsLayer { scaleX = scale; scaleY = scale },
        border = BorderStroke(2.dp, border),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = border)
            Column(Modifier.padding(start = 12.dp)) {
                Text("Pro plan", style = MaterialTheme.typography.titleMedium)
                Text("Unlimited projects", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PulsingDotSample() {
    val transition = rememberInfiniteTransition(label = "pulse")
    val haloScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = 2.2f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Restart),
        label = "haloScale",
    )
    Row(Modifier.padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(32.dp), contentAlignment = Alignment.Center) {
            Box(
                Modifier
                    .size(12.dp)
                    .graphicsLayer { scaleX = haloScale; scaleY = haloScale; alpha = 2.2f - haloScale }
                    .background(MaterialTheme.colorScheme.primary, CircleShape),
            )
            Box(Modifier.size(12.dp).background(MaterialTheme.colorScheme.primary, CircleShape))
        }
        Text("Live · 1,204 listening", Modifier.padding(start = 8.dp), style = MaterialTheme.typography.titleMedium)
    }
}
