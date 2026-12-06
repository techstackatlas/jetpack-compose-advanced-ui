package com.techstackatlas.composeui.components.customui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun DonutProgressSample() {
    val track = MaterialTheme.colorScheme.surfaceVariant
    val progress = MaterialTheme.colorScheme.primary
    Box(Modifier.padding(16.dp).size(140.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize().padding(8.dp)) {
            val stroke = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
            drawArc(track, startAngle = 0f, sweepAngle = 360f, useCenter = false, style = stroke)
            drawArc(progress, startAngle = -90f, sweepAngle = 360f * 0.72f, useCenter = false, style = stroke)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("72%", style = MaterialTheme.typography.headlineMedium)
            Text("of daily goal", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BarChartSample() {
    val values = listOf(40f, 65f, 30f, 80f, 55f, 95f, 70f)
    val days = listOf("M", "T", "W", "T", "F", "S", "S")
    val highlight = MaterialTheme.colorScheme.primary
    val normal = MaterialTheme.colorScheme.secondaryContainer
    Column(Modifier.padding(16.dp).fillMaxWidth()) {
        Canvas(Modifier.fillMaxWidth().height(120.dp)) {
            val slot = size.width / values.size
            val barWidth = slot * 0.6f
            values.forEachIndexed { index, value ->
                val barHeight = size.height * value / values.max()
                drawRoundRect(
                    color = if (value == values.max()) highlight else normal,
                    topLeft = Offset(slot * index + (slot - barWidth) / 2, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(6.dp.toPx()),
                )
            }
        }
        Row(Modifier.fillMaxWidth()) {
            days.forEach { day ->
                Text(day, Modifier.weight(1f), style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FlowLayoutSample() {
    val tags = listOf("Kotlin", "Compose", "Coroutines", "Room", "Hilt", "Navigation", "Testing", "Material 3")
    Layout(
        content = { tags.forEach { SuggestionChip(onClick = { }, label = { Text(it) }) } },
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
    ) { measurables, constraints ->
        val gap = 8.dp.roundToPx()
        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }
        var x = 0
        var y = 0
        var rowHeight = 0
        val positions = placeables.map { placeable ->
            if (x > 0 && x + placeable.width > constraints.maxWidth) {
                x = 0
                y += rowHeight + gap
                rowHeight = 0
            }
            IntOffset(x, y).also {
                x += placeable.width + gap
                rowHeight = maxOf(rowHeight, placeable.height)
            }
        }
        layout(constraints.maxWidth, y + rowHeight) {
            placeables.forEachIndexed { index, placeable -> placeable.placeRelative(positions[index]) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GradientBorderSample() {
    val brush = Brush.sweepGradient(
        listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary, MaterialTheme.colorScheme.primary),
    )
    Box(
        Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .drawBehind {
                drawRoundRect(
                    brush = brush,
                    cornerRadius = CornerRadius(20.dp.toPx()),
                    style = Stroke(width = 3.dp.toPx()),
                )
            }
            .padding(24.dp),
    ) {
        Text("Premium member since 2023", style = MaterialTheme.typography.titleMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun ShadowedCardSample() {
    Column(
        Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .graphicsLayer {
                shadowElevation = 12.dp.toPx()
                shape = RoundedCornerShape(20.dp)
                clip = true
                rotationZ = -2f
            }
            .background(MaterialTheme.colorScheme.surface)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text("Boarding pass", style = MaterialTheme.typography.titleMedium)
        Text("Gate B12 · Seat 14A", style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun GradientTextSample() {
    val brush = Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary))
    Text(
        text = "Learn Compose",
        modifier = Modifier.padding(24.dp),
        style = TextStyle(brush = brush, fontSize = 36.sp, fontWeight = FontWeight.Bold),
    )
}
