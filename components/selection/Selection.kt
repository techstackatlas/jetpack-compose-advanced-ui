package com.techstackatlas.composeui.components.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun CheckboxSample() {
    var checked by remember { mutableStateOf(true) }
    Checkbox(checked = checked, onCheckedChange = { checked = it })
}

@Preview(showBackground = true)
@Composable
fun LabeledCheckboxSample() {
    var agreed by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = agreed, role = Role.Checkbox, onValueChange = { agreed = it })
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = agreed, onCheckedChange = null)
        Spacer(Modifier.width(8.dp))
        Text("I accept the terms of service", style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun TriStateCheckboxSample() {
    val toppings = listOf("Cheese", "Mushrooms", "Olives")
    val checked = remember { mutableStateOf(listOf(true, false, false)) }
    val parentState = when {
        checked.value.all { it } -> ToggleableState.On
        checked.value.none { it } -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckbox(
                state = parentState,
                onClick = { checked.value = List(toppings.size) { parentState != ToggleableState.On } },
            )
            Text("All toppings")
        }
        toppings.forEachIndexed { index, topping ->
            Row(modifier = Modifier.padding(start = 24.dp), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checked.value[index],
                    onCheckedChange = { on ->
                        checked.value = checked.value.mapIndexed { i, v -> if (i == index) on else v }
                    },
                )
                Text(topping)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RadioGroupSample() {
    val options = listOf("Standard (3-5 days)", "Express (1-2 days)", "Pick up in store")
    var selected by remember { mutableStateOf(options[0]) }
    Column(Modifier.selectableGroup()) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(selected = option == selected, onClick = { selected = option }, role = Role.RadioButton)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(selected = option == selected, onClick = null)
                Spacer(Modifier.width(8.dp))
                Text(option)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SwitchSample() {
    var enabled by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Push notifications")
        Switch(checked = enabled, onCheckedChange = { enabled = it })
    }
}

@Preview(showBackground = true)
@Composable
fun IconSwitchSample() {
    var airplane by remember { mutableStateOf(true) }
    Switch(
        checked = airplane,
        onCheckedChange = { airplane = it },
        thumbContent = {
            Icon(
                imageVector = if (airplane) Icons.Filled.Check else Icons.Filled.Close,
                contentDescription = null,
                modifier = Modifier.size(SwitchDefaults.IconSize),
            )
        },
    )
}

@Preview(showBackground = true)
@Composable
fun SliderSample() {
    var volume by remember { mutableFloatStateOf(0.6f) }
    Column {
        Text("Volume ${(volume * 100).toInt()}%")
        Slider(value = volume, onValueChange = { volume = it })
    }
}

@Preview(showBackground = true)
@Composable
fun SteppedSliderSample() {
    var size by remember { mutableFloatStateOf(14f) }
    Column {
        Text("Text size ${size.toInt()} sp")
        Slider(
            value = size,
            onValueChange = { size = it },
            valueRange = 12f..24f,
            steps = 5,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun RangeSliderSample() {
    var range by remember { mutableStateOf(20f..80f) }
    Column {
        Text("Price: $${range.start.toInt()} - $${range.endInclusive.toInt()}")
        RangeSlider(
            value = range,
            onValueChange = { range = it },
            valueRange = 0f..100f,
        )
    }
}
