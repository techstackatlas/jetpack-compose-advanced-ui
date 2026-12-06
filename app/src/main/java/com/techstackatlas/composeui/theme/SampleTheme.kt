package com.techstackatlas.composeui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Light = lightColorScheme(
    primary = Color(0xFF2F66E0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE6FF),
    onPrimaryContainer = Color(0xFF0B1A40),
    secondary = Color(0xFF8A5A00),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE7A3),
    onSecondaryContainer = Color(0xFF2C1A00),
    tertiary = Color(0xFF1E3F9E),
    surface = Color(0xFFFBFBFF),
    surfaceContainer = Color(0xFFF0F2FA),
)

private val Dark = darkColorScheme(
    primary = Color(0xFFB4C8FF),
    onPrimary = Color(0xFF0B2A72),
    primaryContainer = Color(0xFF1E3F9E),
    onPrimaryContainer = Color(0xFFDCE6FF),
    secondary = Color(0xFFFFC24B),
    onSecondary = Color(0xFF452B00),
    secondaryContainer = Color(0xFF633F00),
    onSecondaryContainer = Color(0xFFFFE7A3),
    tertiary = Color(0xFF8FB6FF),
    surface = Color(0xFF11131A),
    surfaceContainer = Color(0xFF1D2029),
)

/** The theme every sample is shown in: Material 3 with the blue of the Learn Kotlin App Development logo. */
@Composable
fun SampleTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) Dark else Light, content = content)
}
