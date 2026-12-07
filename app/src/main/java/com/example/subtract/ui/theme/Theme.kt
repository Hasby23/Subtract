package com.example.subtract.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF3525CD),
    onPrimary = Color(0xFFFFFFFF),

    tertiaryContainer = Color(0xFF1E1B4B),   // Deep indigo-slate hero card in Light Mode
    onTertiaryContainer = Color(0xFFFFFFFF), // Crisp white text on top

    background = Color(0xFFCBDBF5),          // Outer periwinkle backdrop in Light Mode
    onBackground = Color(0xFF0B1C30),
    surface = Color(0xFFCBDBF5),
    onSurface = Color(0xFF0B1C30),           // "Aa" headline & primary text
    onSurfaceVariant = Color(0xFF464555),    // "Aa" body & secondary text
    surfaceContainerLow = Color(0xFFDCE9FF), // Light icy-blue Card color
    outline = Color(0xFF777587)              // Muted top labels ("Headline", "Body")
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFC3C0FF),
    onPrimary = Color(0xFF1A0096),

    tertiaryContainer = Color(0xFF312E81),   // Rich royal indigo hero card in Dark Mode
    onTertiaryContainer = Color(0xFFE0E7FF),  // Soft ice-white text on top

    background = Color(0xFF0A101D),          // Deep navy backdrop in Dark Mode
    onBackground = Color(0xFFD3E4FE),
    surface = Color(0xFF0A101D),
    onSurface = Color(0xFFD3E4FE),           // Light ice-blue "Aa" headline text
    onSurfaceVariant = Color(0xFFC7C4D8),    // Muted lavender-gray "Aa" body text
    surfaceContainerLow = Color(0xFF152033), // Dark slate-navy Card color
    outline = Color(0xFF8A8D9E)              // Muted top labels ("Headline", "Body")
)

@Composable
fun SubtractTheme(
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