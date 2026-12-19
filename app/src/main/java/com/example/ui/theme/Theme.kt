package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val OrXauDarkColorScheme = darkColorScheme(
    primary = TradeBlue,
    onPrimary = Color.White,
    primaryContainer = TradeBlueContainer,
    onPrimaryContainer = OnTradeBlueContainer,
    secondary = BullGreen,
    onSecondary = Color(0xFF021A13),
    secondaryContainer = BullGreenContainer,
    onSecondaryContainer = OnBullGreenContainer,
    tertiary = BearRed,
    onTertiary = Color.White,
    tertiaryContainer = BearRedContainer,
    onTertiaryContainer = OnBearRedContainer,
    background = DeepObsidian,
    onBackground = IceWhite,
    surface = NightNavy,
    onSurface = IceWhite,
    surfaceVariant = SlateSurface,
    onSurfaceVariant = MutedSlateText,
    surfaceContainerLowest = DeepObsidian,
    surfaceContainerLow = NightNavy,
    surfaceContainer = SlateSurface,
    surfaceContainerHigh = SlateElevated,
    surfaceContainerHighest = SlateHigh,
    outline = BorderNavy,
    outlineVariant = GridLineDark,
    error = BearRed,
    onError = Color.White,
    errorContainer = BearRedContainer,
    onErrorContainer = OnBearRedContainer
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun OrXauAcademyTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = OrXauDarkColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
