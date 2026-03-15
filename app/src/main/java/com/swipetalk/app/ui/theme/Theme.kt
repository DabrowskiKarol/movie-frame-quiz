package com.swipetalk.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Indigo,
    secondary = Slate,
    tertiary = SoftIndigo,
    background = Mist,
    surface = GlassWhite,
    onPrimary = GlassWhite,
    onSecondary = GlassWhite,
    onBackground = Ink,
    onSurface = Ink,
    outline = LightStroke,
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8D89FF),
    secondary = Color(0xFF9BA6C1),
    tertiary = Color(0xFF2A3154),
    background = DeepNight,
    surface = DeepNightSurface,
    onPrimary = GlassWhite,
    onSecondary = GlassWhite,
    onBackground = GlassWhite,
    onSurface = GlassWhite,
    outline = DarkStroke,
)

@Composable
fun SwipeTalkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = SwipeTalkTypography,
        content = content,
    )
}
