package com.apkchanlee.simplecardashboard.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = black,
    onPrimary = white,
    secondary = dark_gray,
    onSecondary = white,
    tertiary = light_gray,
    onTertiary = black,
    background = black,
    onBackground = white,
    surface = black,
    onSurface = white
)

@Composable
fun SimpleCarDashboardTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
