package com.lisan.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val LightColors = lightColorScheme(
    primary = Color(0xFF0E9F6E),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8F5E3),
    onPrimaryContainer = Color(0xFF00382A),
    secondary = Color(0xFFF59E0B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE8C2),
    onSecondaryContainer = Color(0xFF3E2800),
    background = Color(0xFFF7FAF9),
    surface = Color(0xFFFFFFFF)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF34D399),
    onPrimary = Color(0xFF00382A),
    primaryContainer = Color(0xFF0B5C43),
    onPrimaryContainer = Color(0xFFC8F5E3),
    secondary = Color(0xFFFBBF24),
    onSecondary = Color(0xFF3E2800),
    secondaryContainer = Color(0xFF5C4300),
    onSecondaryContainer = Color(0xFFFFE8C2),
    background = Color(0xFF0E1513),
    surface = Color(0xFF151F1C)
)

@Composable
fun LoghatiTheme(darkTheme: Boolean, uiLang: String, content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkColors else LightColors
    val direction = if (uiLang == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        MaterialTheme(colorScheme = colors, content = content)
    }
}
