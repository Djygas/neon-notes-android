package com.neonnotes.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Неоновая палитра: чёрный фон, cyan и magenta акценты. */
object Neon {
    val Background = Color(0xFF0A0A0F)
    val Surface = Color(0xFF14141C)
    val SurfaceVariant = Color(0xFF1E1E2A)
    val Cyan = Color(0xFF00E5FF)
    val Magenta = Color(0xFFFF2BD6)
    val Text = Color(0xFFE8F7FF)
    val TextDim = Color(0xFF8A93A6)
}

private val NeonColors = darkColorScheme(
    primary = Neon.Cyan,
    onPrimary = Neon.Background,
    secondary = Neon.Magenta,
    onSecondary = Neon.Background,
    background = Neon.Background,
    onBackground = Neon.Text,
    surface = Neon.Surface,
    onSurface = Neon.Text,
    surfaceVariant = Neon.SurfaceVariant,
    onSurfaceVariant = Neon.TextDim,
    error = Color(0xFFFF4D6D)
)

private val NeonTypography = Typography(
    headlineMedium = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
    titleMedium = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    bodyMedium = TextStyle(fontSize = 14.sp),
    labelSmall = TextStyle(fontSize = 11.sp, letterSpacing = 0.4.sp)
)

@Composable
fun NeonNotesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NeonColors,
        typography = NeonTypography,
        content = content
    )
}
