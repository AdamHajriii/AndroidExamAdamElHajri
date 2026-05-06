package com.example.tunisiaheritagequest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MediterraneanBlue = Color(0xFF1F5E84)
private val MediterraneanBlueDark = Color(0xFF174765)
private val Terracotta = Color(0xFFC86F41)
private val Sand = Color(0xFFD8B27B)
private val Olive = Color(0xFF8D8A56)
private val Parchment = Color(0xFFF7F1E8)
private val WarmWhite = Color(0xFFFFFCF7)
private val SurfaceTint = Color(0xFFECE1D1)
private val Ink = Color(0xFF2D2A26)

private val LightScheme = lightColorScheme(
    primary = MediterraneanBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD4E6F1),
    onPrimaryContainer = MediterraneanBlueDark,
    secondary = Terracotta,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF2D8CA),
    onSecondaryContainer = Color(0xFF5E2F18),
    tertiary = Sand,
    onTertiary = Ink,
    tertiaryContainer = Color(0xFFF3E7CF),
    onTertiaryContainer = Ink,
    background = Parchment,
    onBackground = Ink,
    surface = WarmWhite,
    onSurface = Ink,
    surfaceVariant = SurfaceTint,
    onSurfaceVariant = Color(0xFF5D554C),
    outline = Color(0xFFB8A894),
    outlineVariant = Color(0xFFD8CCBC),
    error = Color(0xFFB3261E),
    onError = Color.White
)

private val DarkScheme = darkColorScheme(
    primary = Color(0xFF8AB9D6),
    secondary = Color(0xFFF0A57A),
    tertiary = Color(0xFFE4C78F),
    background = Color(0xFF181614),
    surface = Color(0xFF201D1A),
    onSurface = Color(0xFFF2ECE4)
)

@Composable
fun TunisiaHeritageQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightScheme,
        content = content
    )
}
