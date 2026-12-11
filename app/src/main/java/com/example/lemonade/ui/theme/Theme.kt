package com.example.lemonade.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF6A5F00),
    primaryContainer = Color(0xFFF9E44C),
    tertiaryContainer = Color(0xFFC3E8D0)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFDBC831),
    primaryContainer = Color(0xFF504700),
    tertiaryContainer = Color(0xFF2B4D3A)
)

@Composable
fun LemonadeTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
