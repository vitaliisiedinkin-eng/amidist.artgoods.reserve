package amidist.artgoods.reserve.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = AmiPrimaryDark,
    onPrimary = Color(0xFF3B1406),
    secondary = AmiAccentDark,
    tertiary = AmiWarning,
    background = Color(0xFF1B1715),
    surface = Color(0xFF241F1C),
    onBackground = Color(0xFFFFF2EA),
    onSurface = Color(0xFFFFF2EA),
    onSurfaceVariant = Color(0xFFD6C3B8),
    outline = Color(0xFF6B5D55),
    error = Color(0xFFFFB4AB),
)

private val LightColorScheme = lightColorScheme(
    primary = AmiPrimary,
    onPrimary = AmiOnPrimary,
    secondary = AmiAccent,
    tertiary = AmiWarning,
    background = AmiBackground,
    surface = AmiSurface,
    onBackground = AmiOnSurface,
    onSurface = AmiOnSurface,
    onSurfaceVariant = AmiMuted,
    outline = AmiBorder,
    error = Color(0xFFB3261E),
)

@Composable
fun ProductAppSKQKTTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
