package io.github.mayerdoacoder.hisab.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Cloth cover of a shop ledger (khata). Used only for the one leading panel on a screen. */
internal val KhataRed = Color(0xFF8E1B2E)
internal val KhataSpine = Color(0xFF6B1120)
internal val KhataThread = Color(0xFFF3D9A4)

private val Ink = Color(0xFF1E3A6E)
private val InkDark = Color(0xFF0E2347)
private val InkWash = Color(0xFFDCE6F7)
private val Paper = Color(0xFFFAF7EF)
private val Body = Color(0xFF17202E)
private val BodyMuted = Color(0xFF465367)
private val Marigold = Color(0xFFFFE0A3)
private val MarigoldInk = Color(0xFF4A3200)

// Light only. The specification defines no dark theme.
private val HisabColors =
    lightColorScheme(
        primary = Ink,
        onPrimary = Color.White,
        primaryContainer = InkWash,
        onPrimaryContainer = InkDark,
        secondary = Color(0xFF3F557C),
        onSecondary = Color.White,
        secondaryContainer = InkWash,
        onSecondaryContainer = InkDark,
        tertiary = MarigoldInk,
        onTertiary = Color.White,
        tertiaryContainer = Marigold,
        onTertiaryContainer = MarigoldInk,
        background = Paper,
        onBackground = Body,
        surface = Paper,
        onSurface = Body,
        surfaceVariant = Color(0xFFE6ECF5),
        onSurfaceVariant = BodyMuted,
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = Color.White,
        surfaceContainer = Color.White,
        surfaceContainerHigh = Color(0xFFEBF0F8),
        surfaceContainerHighest = Color(0xFFE2E9F4),
        outline = Color(0xFF6C7A90),
        outlineVariant = Color(0xFFCBD5E3),
    )

// HisabText applies the script-specific families without changing these sizes or line heights.
private val HisabTypography =
    Typography(
        displaySmall = TextStyle(fontSize = 32.sp, lineHeight = 46.sp, fontWeight = FontWeight.Bold),
        headlineMedium = TextStyle(fontSize = 22.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold),
        headlineSmall = TextStyle(fontSize = 20.sp, lineHeight = 30.sp, fontWeight = FontWeight.SemiBold),
        titleLarge = TextStyle(fontSize = 18.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold),
        titleMedium = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold),
        bodyLarge = TextStyle(fontSize = 14.sp, lineHeight = 22.sp),
        bodyMedium = TextStyle(fontSize = 13.sp, lineHeight = 20.sp),
        labelLarge = TextStyle(fontSize = 15.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold),
        labelMedium = TextStyle(fontSize = 12.sp, lineHeight = 18.sp, fontWeight = FontWeight.Medium),
    )

private val HisabShapes =
    Shapes(
        small = RoundedCornerShape(8.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(16.dp),
    )

@Composable
internal fun HisabTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HisabColors,
        shapes = HisabShapes,
        typography = HisabTypography,
        content = content,
    )
}
