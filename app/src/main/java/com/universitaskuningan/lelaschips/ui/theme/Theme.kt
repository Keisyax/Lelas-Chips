package com.universitaskuningan.lelaschips.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LelasChipsColorScheme = lightColorScheme(
    primary = MaroonPrimary,
    onPrimary = PureWhite,
    primaryContainer = DarkMaroon,
    secondary = GoldenYellow,
    onSecondary = DarkText,
    background = PureWhite,
    onBackground = DarkText,
    surface = PureWhite,
    onSurface = DarkText,
    surfaceVariant = LightGrayBg,
    onSurfaceVariant = SecondaryText,
    outline = BorderGray
)

@Composable
fun LelasChipsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LelasChipsColorScheme,
        typography = Typography,
        content = content
    )
}