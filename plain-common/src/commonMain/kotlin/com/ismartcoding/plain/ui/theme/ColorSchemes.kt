package com.ismartcoding.plain.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val GoldPrimary = Color(0xFFD4AF37)
internal val GoldDark = Color(0xFF996515)
internal val GoldContainerDark = Color(0xFF4A350B)
internal val GoldContainerLight = Color(0xFFF7E7B4)

internal val LightColors = lightColorScheme(
    primary = GoldDark, onPrimary = Color(0xFFFFFFFF),
    primaryContainer = GoldContainerLight, onPrimaryContainer = Color(0xFF2B1D00),
    inversePrimary = GoldPrimary,
    secondary = GoldDark, onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF2E2BA), onSecondaryContainer = Color(0xFF2B1D00),
    tertiary = Color(0xFF7D5800), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDFA0), onTertiaryContainer = Color(0xFF261900),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFFFBFF), onBackground = Color(0xFF1C1C1E),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFFEEE8D8), onSurfaceVariant = Color(0xFF5C5442),
    surfaceTint = GoldDark.copy(alpha = 0.05f),
    inverseSurface = Color(0xFF1C1C1E), inverseOnSurface = Color(0xFFFFFFFF),
    outline = Color(0xFFC8BEAA), outlineVariant = Color(0xFFE5DEC9),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFBFF), surfaceDim = Color(0xFFDAD5C8),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFF9F5EB),
    surfaceContainer = Color(0xFFF3EFE4), surfaceContainerHigh = Color(0xFFEDE8DC),
    surfaceContainerHighest = Color(0xFFE7E2D5),
)

internal val DarkColors = darkColorScheme(
    primary = GoldPrimary, onPrimary = Color(0xFF1A1400),
    primaryContainer = GoldContainerDark, onPrimaryContainer = GoldContainerLight,
    inversePrimary = GoldDark,
    secondary = GoldPrimary, onSecondary = Color(0xFF1A1400),
    secondaryContainer = Color(0xFF3E2F0E), onSecondaryContainer = Color(0xFFF2E2BA),
    tertiary = Color(0xFFE6C86E), onTertiary = Color(0xFF261900),
    tertiaryContainer = Color(0xFF59400A), onTertiaryContainer = Color(0xFFFFDFA0),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF121212), onBackground = Color(0xFFEAE3D2),
    surface = Color(0xFF1A1A1A), onSurface = Color(0xFFEAE3D2),
    surfaceVariant = Color(0xFF26231C), onSurfaceVariant = Color(0xFFB5AA92),
    surfaceTint = GoldPrimary.copy(alpha = 0.08f),
    inverseSurface = Color(0xFFF2EFE7), inverseOnSurface = Color(0xFF121212),
    outline = Color(0xFF4A4335), outlineVariant = Color(0xFF332E24),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF383328),
    surfaceDim = Color(0xFF101010),
    surfaceContainer = Color(0xFF1E1C17),
    surfaceContainerLowest = Color(0xFF0C0C0C),
    surfaceContainerLow = Color(0xFF171612),
    surfaceContainerHigh = Color(0xFF26231D),
    surfaceContainerHighest = Color(0xFF312D25),
)

internal val AmoledColors = DarkColors.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF000000),
    surfaceVariant = Color(0xFF1A1812),
    surfaceDim = Color(0xFF000000),
)
