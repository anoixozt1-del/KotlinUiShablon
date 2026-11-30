package com.example.uikit

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext

class Palette(val name: String, val seed: Color)

val Palettes = listOf(
    Palette("Gök", Color(0xFF3F6BDB)),
    Palette("Ýaşyl", Color(0xFF2E7D32)),
    Palette("Gyzyl", Color(0xFFC62828)),
    Palette("Melewşe", Color(0xFF7E57C2)),
    Palette("Mämişi", Color(0xFFEF6C00)),
    Palette("Firuzeý", Color(0xFF00897B)),
)

private val Rose = Color(0xFFB0476B)
private val Grey = Color(0xFF5F6368)

fun schemeFor(seed: Color, dark: Boolean): ColorScheme {
    return if (!dark) {
        lightColorScheme(
            primary = seed,
            onPrimary = Color.White,
            primaryContainer = lerp(seed, Color.White, 0.82f),
            onPrimaryContainer = lerp(seed, Color.Black, 0.65f),
            secondary = lerp(seed, Grey, 0.55f),
            onSecondary = Color.White,
            secondaryContainer = lerp(seed, Color.White, 0.88f),
            onSecondaryContainer = lerp(seed, Color.Black, 0.7f),
            tertiary = lerp(seed, Rose, 0.55f),
            onTertiary = Color.White,
            tertiaryContainer = lerp(Rose, Color.White, 0.85f),
            onTertiaryContainer = Color(0xFF3A0B1E),
            background = lerp(seed, Color.White, 0.97f),
            onBackground = Color(0xFF1B1B1F),
            surface = lerp(seed, Color.White, 0.97f),
            onSurface = Color(0xFF1B1B1F),
            surfaceVariant = lerp(seed, Color.White, 0.9f),
            onSurfaceVariant = Color(0xFF45464F),
            outline = Color(0xFF767680),
            outlineVariant = Color(0xFFC7C5D0),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = lerp(seed, Color.White, 0.95f),
            surfaceContainer = lerp(seed, Color.White, 0.93f),
            surfaceContainerHigh = lerp(seed, Color.White, 0.91f),
            surfaceContainerHighest = lerp(seed, Color.White, 0.89f),
        )
    } else {
        darkColorScheme(
            primary = lerp(seed, Color.White, 0.55f),
            onPrimary = lerp(seed, Color.Black, 0.7f),
            primaryContainer = lerp(seed, Color.Black, 0.5f),
            onPrimaryContainer = lerp(seed, Color.White, 0.8f),
            secondary = lerp(lerp(seed, Grey, 0.55f), Color.White, 0.55f),
            onSecondary = Color(0xFF1B1B1F),
            secondaryContainer = lerp(seed, Color.Black, 0.65f),
            onSecondaryContainer = lerp(seed, Color.White, 0.85f),
            tertiary = lerp(Rose, Color.White, 0.55f),
            onTertiary = Color(0xFF3A0B1E),
            tertiaryContainer = lerp(Rose, Color.Black, 0.55f),
            onTertiaryContainer = lerp(Rose, Color.White, 0.85f),
            background = lerp(seed, Color.Black, 0.92f),
            onBackground = Color(0xFFE4E1E6),
            surface = lerp(seed, Color.Black, 0.92f),
            onSurface = Color(0xFFE4E1E6),
            surfaceVariant = lerp(seed, Color.Black, 0.8f),
            onSurfaceVariant = Color(0xFFC7C5D0),
            outline = Color(0xFF918F9A),
            outlineVariant = Color(0xFF45464F),
            surfaceContainerLowest = lerp(seed, Color.Black, 0.95f),
            surfaceContainerLow = lerp(seed, Color.Black, 0.9f),
            surfaceContainer = lerp(seed, Color.Black, 0.87f),
            surfaceContainerHigh = lerp(seed, Color.Black, 0.84f),
            surfaceContainerHighest = lerp(seed, Color.Black, 0.8f),
        )
    }
}

/** mode: 0 = ulgam, 1 = ýagty, 2 = garaňky */
@Composable
fun UiKitTheme(
    mode: Int,
    palette: Int,
    dynamic: Boolean,
    content: @Composable () -> Unit,
) {
    val dark = when (mode) {
        1 -> false
        2 -> true
        else -> isSystemInDarkTheme()
    }
    val ctx = LocalContext.current
    val scheme = if (dynamic && Build.VERSION.SDK_INT >= 31) {
        if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
    } else {
        schemeFor(Palettes[palette].seed, dark)
    }
    MaterialTheme(colorScheme = scheme, content = content)
}
