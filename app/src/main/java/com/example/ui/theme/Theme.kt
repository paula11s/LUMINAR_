package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LuminarLightColorScheme = lightColorScheme(
    primary = LuminarViolet,
    onPrimary = Color.White,
    primaryContainer = LuminarVioletSoft,
    onPrimaryContainer = LuminarVioletDeep,
    secondary = LuminarOrange,
    onSecondary = Color.White,
    secondaryContainer = LuminarOrangeSoft,
    onSecondaryContainer = LuminarInk,
    tertiary = LuminarRose,
    onTertiary = Color.White,
    tertiaryContainer = LuminarRoseSoft,
    onTertiaryContainer = LuminarInk,
    background = LuminarCream,
    onBackground = LuminarInk,
    surface = LuminarCreamSurface,
    onSurface = LuminarInk,
    surfaceVariant = LuminarSand,
    onSurfaceVariant = LuminarMutedInk,
    outline = LuminarOutline,
    outlineVariant = LuminarSand,
    error = LuminarError,
    onError = Color.White
)

private val LuminarShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun LuminarTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LuminarLightColorScheme,
        typography = Typography,
        shapes = LuminarShapes,
        content = content
    )
}
