package com.professorassistant.app.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.professorassistant.app.core.settings.ThemeMode

private val DeepNavy = Color(0xFF07111F)
private val Graphite = Color(0xFF101B29)
private val Cyan = Color(0xFF50D8FF)
private val ElectricBlue = Color(0xFF5A8FFF)
private val Violet = Color(0xFF9D86FF)

private val DarkColors = darkColorScheme(
    primary = Cyan,
    onPrimary = DeepNavy,
    secondary = ElectricBlue,
    tertiary = Violet,
    background = DeepNavy,
    surface = Graphite,
    surfaceVariant = Color(0xFF19283A),
    onBackground = Color(0xFFEAF4FF),
    onSurface = Color(0xFFEAF4FF),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF00658A),
    secondary = Color(0xFF3157A5),
    tertiary = Color(0xFF6854A5),
    background = Color(0xFFF4F8FC),
    surface = Color(0xFFFFFFFF),
)

@Composable
fun ProfessorTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
