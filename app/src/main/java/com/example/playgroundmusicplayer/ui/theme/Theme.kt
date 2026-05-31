package com.example.playgroundmusicplayer.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val lightScheme = lightColorScheme(
    primary = Color(0xFF1DB954),
    onPrimary = Color.Black,

    primaryContainer = Color(0xFF1AA34A),
    onPrimaryContainer = Color.Black,

    background = Color(0xFF121212),
    onBackground = Color.White,

    surface = Color(0xFF181818),
    onSurface = Color(0xFFFFFFFF),

    surfaceVariant = Color(0xFF222222),
    onSurfaceVariant = Color(0xFFB3B3B3),

    error = Color(0xFFE91429),
    onError = Color.White,

    outline = Color(0xFF2A2A2A)
)

private val darkScheme = darkColorScheme(
    primary = Color(0xFF1DB954),
    onPrimary = Color.Black,

    primaryContainer = Color(0xFF1AA34A),
    onPrimaryContainer = Color.Black,

    background = Color(0xFF121212),
    onBackground = Color.White,

    surface = Color(0xFF181818),
    onSurface = Color(0xFFFFFFFF),

    surfaceVariant = Color(0xFF222222),
    onSurfaceVariant = Color(0xFFB3B3B3),

    error = Color(0xFFE91429),
    onError = Color.White,

    outline = Color(0xFF2A2A2A)
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

val unspecified_scheme = ColorFamily(
    Color.Unspecified, Color.Unspecified, Color.Unspecified, Color.Unspecified
)

@Composable
fun PlaygroundMusicPlayerTheme(
    darkTheme: Boolean = true,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable() () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> darkScheme
        else -> lightScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}