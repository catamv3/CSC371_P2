package com.example.csc371_p2.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = TruePurple,
    onPrimary = White,
    secondary = Orchid,
    onSecondary = White,
    tertiary = DarkViolet,
    onTertiary = White,
    background = Mauve,
    onBackground = Indigo,
    surface = Mauve,
    onSurface = Indigo,
    error = RebeccaPurple,
    onError = White,
    primaryContainer = Orchid,
    onPrimaryContainer = Indigo,
    secondaryContainer = DarkViolet,
    onSecondaryContainer = White
)

// ---------- Dark Mode (Blues) ----------
private val DarkColorScheme = darkColorScheme(
    primary = RoyalBlue,
    onPrimary = White,
    secondary = SteelBlue,
    onSecondary = White,
    tertiary = SkyBlue,
    onTertiary = NavyBlue,
    background = MidnightBlue,
    onBackground = BabyBlue,
    surface = NavyBlue,
    onSurface = SkyBlue,
    error = SteelBlue,
    onError = White,
    primaryContainer = RoyalBlue,
    onPrimaryContainer = BabyBlue,
    secondaryContainer = SkyBlue,
    onSecondaryContainer = MidnightBlue
)

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */


@Composable
fun CSC371_P2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}