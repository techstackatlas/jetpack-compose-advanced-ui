package com.techstackatlas.composeui.components.textfields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun FilledTextFieldSample() {
    var name by remember { mutableStateOf("") }
    TextField(
        value = name,
        onValueChange = { name = it },
        label = { Text("Full name") },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
fun OutlinedTextFieldSample() {
    var city by remember { mutableStateOf("") }
    OutlinedTextField(
        value = city,
        onValueChange = { city = it },
        label = { Text("City") },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
fun IconsTextFieldSample() {
    var email by remember { mutableStateOf("alex@example.com") }
    OutlinedTextField(
        value = email,
        onValueChange = { email = it },
        label = { Text("Email") },
        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
        trailingIcon = {
            IconButton(onClick = { email = "" }) {
                Icon(Icons.Filled.Clear, contentDescription = "Clear email")
            }
        },
        supportingText = { Text("We only use it to send receipts") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
fun ErrorTextFieldSample() {
    var email by remember { mutableStateOf("alex@example") }
    val isError = !email.contains(".")
    OutlinedTextField(
        value = email,
        onValueChange = { email = it },
        label = { Text("Email") },
        isError = isError,
        supportingText = { if (isError) Text("Enter a valid email address") },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
fun CounterTextFieldSample() {
    val limit = 20
    var title by remember { mutableStateOf("Weekend trip") }
    OutlinedTextField(
        value = title,
        onValueChange = { if (it.length <= limit) title = it },
        label = { Text("Album title") },
        supportingText = {
            Text("${title.length} / $limit", modifier = Modifier.fillMaxWidth())
        },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
fun MultiLineTextFieldSample() {
    var message by remember { mutableStateOf("") }
    OutlinedTextField(
        value = message,
        onValueChange = { message = it },
        label = { Text("Message") },
        placeholder = { Text("Tell us what happened") },
        minLines = 3,
        maxLines = 5,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Preview(showBackground = true)
@Composable
fun PasswordTextFieldSample() {
    var password by remember { mutableStateOf("hunter2") }
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    imageVector = if (visible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                    contentDescription = if (visible) "Hide password" else "Show password",
                )
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
fun CodeTextFieldSample() {
    var code by remember { mutableStateOf("") }
    OutlinedTextField(
        value = code,
        onValueChange = { if (it.length <= 6 && it.all(Char::isDigit)) code = it },
        label = { Text("Verification code") },
        supportingText = { Text("6 digits from the SMS") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        singleLine = true,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun DockedSearchBarSample() {
    var query by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    DockedSearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                query = query,
                onQueryChange = { query = it },
                onSearch = { expanded = false },
                expanded = expanded,
                onExpandedChange = { expanded = it },
                placeholder = { Text("Search recipes") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            )
        },
        expanded = expanded,
        onExpandedChange = { expanded = it },
    ) {
        Text("Pasta", modifier = Modifier.fillMaxWidth().padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun SearchFieldSample() {
    var query by remember { mutableStateOf("") }
    TextField(
        value = query,
        onValueChange = { query = it },
        placeholder = { Text("Search messages") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedIndicatorColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ExposedDropdownSample() {
    val countries = listOf("Canada", "India", "Japan", "Brazil")
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(countries[1]) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text("Country") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            countries.forEach { country ->
                DropdownMenuItem(
                    text = { Text(country) },
                    onClick = { selected = country; expanded = false },
                )
            }
        }
    }
}
