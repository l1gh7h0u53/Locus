package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext

/**
 * CompositionLocal exposing the resolved effective theme polarity (`true` = Dark, `false` = Light)
 * regardless of the underlying Android system dark mode setting.
 */
val LocalDarkTheme = compositionLocalOf { false }

/**
 * CompositionLocal exposing the active [ColorVisionMode] so cards, chips, and callouts can render
 * supplementary non-color patterns, bolder strokes, and check icons.
 */
val LocalColorVisionMode = compositionLocalOf { ColorVisionMode.STANDARD }

// Standard light color scheme (Expressive)
private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceContainerLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    onBackground = OnBackgroundLight,
    onSurface = OnSurfaceLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight
)

// Standard dark color scheme (Expressive)
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = SurfaceContainerDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    onBackground = OnBackgroundDark,
    onSurface = OnSurfaceDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark
)

// Red-Green Safe (Protanopia / Deuteranopia) Light & Dark
private val RedGreenLightColorScheme = lightColorScheme(
    primary = RedGreenPrimaryLight,
    onPrimary = RedGreenOnPrimaryLight,
    primaryContainer = RedGreenPrimaryContainerLight,
    onPrimaryContainer = RedGreenOnPrimaryContainerLight,
    secondary = RedGreenSecondaryLight,
    onSecondary = RedGreenOnSecondaryLight,
    secondaryContainer = RedGreenSecondaryContainerLight,
    onSecondaryContainer = RedGreenOnSecondaryContainerLight,
    tertiary = RedGreenTertiaryLight,
    onTertiary = RedGreenOnTertiaryLight,
    tertiaryContainer = RedGreenTertiaryContainerLight,
    onTertiaryContainer = RedGreenOnTertiaryContainerLight,
    error = RedGreenErrorLight,
    onError = RedGreenOnSecondaryLight,
    errorContainer = RedGreenErrorContainerLight,
    onErrorContainer = RedGreenOnSecondaryContainerLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceContainerLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    onBackground = OnBackgroundLight,
    onSurface = OnSurfaceLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight
)

private val RedGreenDarkColorScheme = darkColorScheme(
    primary = RedGreenPrimaryDark,
    onPrimary = RedGreenOnPrimaryDark,
    primaryContainer = RedGreenPrimaryContainerDark,
    onPrimaryContainer = RedGreenOnPrimaryContainerDark,
    secondary = RedGreenSecondaryDark,
    onSecondary = RedGreenOnSecondaryDark,
    secondaryContainer = RedGreenSecondaryContainerDark,
    onSecondaryContainer = RedGreenOnSecondaryContainerDark,
    tertiary = RedGreenTertiaryDark,
    onTertiary = RedGreenOnTertiaryDark,
    tertiaryContainer = RedGreenTertiaryContainerDark,
    onTertiaryContainer = RedGreenOnTertiaryContainerDark,
    error = RedGreenSecondaryDark,
    onError = RedGreenOnSecondaryDark,
    errorContainer = RedGreenSecondaryContainerDark,
    onErrorContainer = RedGreenOnSecondaryContainerDark,
    background = RedGreenBackgroundDark,
    surface = RedGreenSurfaceDark,
    surfaceVariant = RedGreenSurfaceContainerDark,
    surfaceContainer = RedGreenSurfaceContainerDark,
    surfaceContainerHigh = RedGreenSurfaceContainerHighDark,
    onBackground = OnBackgroundDark,
    onSurface = OnSurfaceDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark
)

// Blue-Yellow Safe (Tritanopia) Light & Dark
private val BlueYellowLightColorScheme = lightColorScheme(
    primary = BlueYellowPrimaryLight,
    onPrimary = BlueYellowOnPrimaryLight,
    primaryContainer = BlueYellowPrimaryContainerLight,
    onPrimaryContainer = BlueYellowOnPrimaryContainerLight,
    secondary = BlueYellowSecondaryLight,
    onSecondary = BlueYellowOnSecondaryLight,
    secondaryContainer = BlueYellowSecondaryContainerLight,
    onSecondaryContainer = BlueYellowOnSecondaryContainerLight,
    tertiary = BlueYellowTertiaryLight,
    onTertiary = BlueYellowOnTertiaryLight,
    tertiaryContainer = BlueYellowTertiaryContainerLight,
    onTertiaryContainer = BlueYellowOnTertiaryContainerLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceContainerLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    onBackground = OnBackgroundLight,
    onSurface = OnSurfaceLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight
)

private val BlueYellowDarkColorScheme = darkColorScheme(
    primary = BlueYellowPrimaryDark,
    onPrimary = BlueYellowOnPrimaryDark,
    primaryContainer = BlueYellowPrimaryContainerDark,
    onPrimaryContainer = BlueYellowOnPrimaryContainerDark,
    secondary = BlueYellowSecondaryDark,
    onSecondary = BlueYellowOnSecondaryDark,
    secondaryContainer = BlueYellowSecondaryContainerDark,
    onSecondaryContainer = BlueYellowOnSecondaryContainerDark,
    tertiary = BlueYellowTertiaryDark,
    onTertiary = BlueYellowOnTertiaryDark,
    tertiaryContainer = BlueYellowTertiaryContainerDark,
    onTertiaryContainer = BlueYellowOnTertiaryContainerDark,
    background = BlueYellowBackgroundDark,
    surface = BlueYellowSurfaceDark,
    surfaceVariant = BlueYellowSurfaceContainerDark,
    surfaceContainer = BlueYellowSurfaceContainerDark,
    surfaceContainerHigh = BlueYellowSurfaceContainerHighDark,
    onBackground = OnBackgroundDark,
    onSurface = OnSurfaceDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark
)

// Monochrome High Contrast (Achromatopsia) Light & Dark
private val MonochromeLightColorScheme = lightColorScheme(
    primary = MonoPrimaryLight,
    onPrimary = MonoOnPrimaryLight,
    primaryContainer = MonoPrimaryContainerLight,
    onPrimaryContainer = MonoOnPrimaryContainerLight,
    secondary = MonoSecondaryLight,
    onSecondary = MonoOnSecondaryLight,
    secondaryContainer = MonoSecondaryContainerLight,
    onSecondaryContainer = MonoOnSecondaryContainerLight,
    tertiary = MonoSecondaryLight,
    onTertiary = MonoOnSecondaryLight,
    tertiaryContainer = MonoSecondaryContainerLight,
    onTertiaryContainer = MonoOnSecondaryContainerLight,
    error = MonoPrimaryLight,
    onError = MonoOnPrimaryLight,
    errorContainer = MonoPrimaryContainerLight,
    onErrorContainer = MonoOnPrimaryContainerLight,
    background = MonoBackgroundLight,
    surface = MonoSurfaceLight,
    surfaceVariant = MonoSurfaceContainerLight,
    surfaceContainer = MonoSurfaceContainerLight,
    surfaceContainerHigh = MonoSurfaceContainerHighLight,
    onBackground = MonoPrimaryLight,
    onSurface = MonoPrimaryLight,
    onSurfaceVariant = MonoSecondaryLight,
    outline = MonoOutlineLight,
    outlineVariant = MonoPrimaryContainerLight
)

private val MonochromeDarkColorScheme = darkColorScheme(
    primary = MonoPrimaryDark,
    onPrimary = MonoOnPrimaryDark,
    primaryContainer = MonoPrimaryContainerDark,
    onPrimaryContainer = MonoOnPrimaryContainerDark,
    secondary = MonoSecondaryDark,
    onSecondary = MonoOnSecondaryDark,
    secondaryContainer = MonoSecondaryContainerDark,
    onSecondaryContainer = MonoOnSecondaryContainerDark,
    tertiary = MonoSecondaryDark,
    onTertiary = MonoOnSecondaryDark,
    tertiaryContainer = MonoSecondaryContainerDark,
    onTertiaryContainer = MonoOnSecondaryContainerDark,
    error = MonoPrimaryDark,
    onError = MonoOnPrimaryDark,
    errorContainer = MonoPrimaryContainerDark,
    onErrorContainer = MonoOnPrimaryContainerDark,
    background = MonoBackgroundDark,
    surface = MonoSurfaceDark,
    surfaceVariant = MonoSurfaceContainerDark,
    surfaceContainer = MonoSurfaceContainerDark,
    surfaceContainerHigh = MonoSurfaceContainerHighDark,
    onBackground = MonoPrimaryDark,
    onSurface = MonoPrimaryDark,
    onSurfaceVariant = MonoSecondaryDark,
    outline = MonoOutlineDark,
    outlineVariant = MonoPrimaryContainerDark
)

// Senior High Contrast Light (Expressive Senior Mode)
private val SeniorLightColorScheme = lightColorScheme(
    primary = SeniorPrimaryLight,
    onPrimary = SeniorBackgroundLight,
    primaryContainer = SeniorSurfaceContainerLight,
    onPrimaryContainer = SeniorOnBackgroundLight,
    secondary = SeniorSecondaryLight,
    onSecondary = SeniorBackgroundLight,
    secondaryContainer = SeniorSurfaceContainerLight,
    onSecondaryContainer = SeniorOnBackgroundLight,
    tertiary = SeniorPrimaryLight,
    onTertiary = SeniorBackgroundLight,
    tertiaryContainer = SeniorSurfaceContainerLight,
    onTertiaryContainer = SeniorOnBackgroundLight,
    background = SeniorBackgroundLight,
    surface = SeniorSurfaceLight,
    surfaceVariant = SeniorSurfaceContainerLight,
    surfaceContainer = SeniorSurfaceContainerLight,
    onBackground = SeniorOnBackgroundLight,
    onSurface = SeniorOnBackgroundLight,
    onSurfaceVariant = SeniorOnBackgroundLight,
    outline = SeniorOutlineLight,
    outlineVariant = SeniorOutlineLight
)

// Senior High Contrast Dark (Expressive Senior Mode)
private val SeniorDarkColorScheme = darkColorScheme(
    primary = SeniorPrimaryDark,
    onPrimary = SeniorBackgroundDark,
    primaryContainer = SeniorSurfaceContainerDark,
    onPrimaryContainer = SeniorOnBackgroundDark,
    secondary = SeniorSecondaryDark,
    onSecondary = SeniorBackgroundDark,
    secondaryContainer = SeniorSurfaceContainerDark,
    onSecondaryContainer = SeniorOnBackgroundDark,
    tertiary = SeniorPrimaryDark,
    onTertiary = SeniorBackgroundDark,
    tertiaryContainer = SeniorSurfaceContainerDark,
    onTertiaryContainer = SeniorOnBackgroundDark,
    background = SeniorBackgroundDark,
    surface = SeniorSurfaceDark,
    surfaceVariant = SeniorSurfaceContainerDark,
    surfaceContainer = SeniorSurfaceContainerDark,
    onBackground = SeniorOnBackgroundDark,
    onSurface = SeniorOnSurfaceDark,
    onSurfaceVariant = SeniorOnBackgroundDark,
    outline = SeniorOutlineDark,
    outlineVariant = SeniorOutlineDark
)

// Helper extension to darken colors dynamically for lighter backgrounds to maintain crisp readability
private fun androidx.compose.ui.graphics.Color.darken(factor: Float = 0.7f): androidx.compose.ui.graphics.Color {
    return androidx.compose.ui.graphics.Color(
        red = this.red * factor,
        green = this.green * factor,
        blue = this.blue * factor,
        alpha = this.alpha
    )
}

/**
 * =========================================================================================
 * FEATURE: Material 3 Expressive Application Theme (TippyTheme)
 * =========================================================================================
 *
 * Description:
 * Central Material 3 theming composable applying colors, typography, and elevation scales.
 * Resolves theme colors in priority order:
 * 1. Color-Vision-Deficiency Palettes ([ColorVisionMode.RED_GREEN_SAFE],
 *    [ColorVisionMode.BLUE_YELLOW_SAFE], [ColorVisionMode.MONOCHROME_HIGH_CONTRAST]), bypassing
 *    dynamic wallpaper extraction so safe chromatic pairs remain preserved in Light and Dark modes.
 * 2. Senior High-Contrast Dark/Light: Pure black/white surfaces with stark AAA contrast.
 * 3. Dynamic M3 (Android 12+ / API 31+): Monet system wallpaper-extracted dynamic palette.
 * 4. Expressive M3 Static Fallback: Hand-tuned light and dark palettes with optimal tonal contrast.
 *
 * Typography Adaptation:
 * - When [isSeniorMode] is true, swaps standard typography for [SeniorTypography] featuring
 *   drastically increased font sizes (+20-30%) and bold visual weights for elder accessibility.
 *
 * @param darkTheme Whether dark theme should be rendered (defaults to system setting).
 * @param isSeniorMode Accessibility flag activating enlarged fonts and high-contrast colors.
 * @param dynamicColor Whether Android 12+ dynamic wallpaper color should be preferred.
 * @param colorVisionMode Active color-blindness accessibility palette selection.
 * @param content Composable UI tree wrapped within this theme.
 * =========================================================================================
 */
@Composable
fun TippyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isSeniorMode: Boolean = false,
    dynamicColor: Boolean = true,
    colorVisionMode: ColorVisionMode = ColorVisionMode.STANDARD,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        colorVisionMode == ColorVisionMode.RED_GREEN_SAFE -> {
            if (darkTheme) RedGreenDarkColorScheme else RedGreenLightColorScheme
        }
        colorVisionMode == ColorVisionMode.BLUE_YELLOW_SAFE -> {
            if (darkTheme) BlueYellowDarkColorScheme else BlueYellowLightColorScheme
        }
        colorVisionMode == ColorVisionMode.MONOCHROME_HIGH_CONTRAST -> {
            if (darkTheme) MonochromeDarkColorScheme else MonochromeLightColorScheme
        }
        isSeniorMode -> {
            if (darkTheme) SeniorDarkColorScheme else SeniorLightColorScheme
        }
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            val baseScheme = if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            // Guard against system/ROM palettes whose background luminance mismatches requested polarity
            val polarityValid = if (darkTheme) {
                baseScheme.background.luminance() < 0.5f
            } else {
                baseScheme.background.luminance() >= 0.5f
            }
            if (!polarityValid) {
                if (darkTheme) DarkColorScheme else LightColorScheme
            } else if (darkTheme) {
                baseScheme.copy(
                    tertiary = TertiaryDark,
                    tertiaryContainer = TertiaryContainerDark,
                    onTertiaryContainer = OnTertiaryContainerDark,
                    onSurfaceVariant = OnSurfaceVariantDark,
                    onSurface = OnSurfaceDark
                )
            } else {
                baseScheme.copy(
                    primary = baseScheme.primary.darken(0.75f),
                    secondary = baseScheme.secondary.darken(0.75f),
                    outline = baseScheme.outline.darken(0.75f)
                )
            }
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Adapt typography scale based on senior state
    val chosenTypography = if (isSeniorMode) {
        androidx.compose.material3.Typography(
            displayLarge = SeniorTypography.displayLarge,
            displayMedium = SeniorTypography.displayMedium,
            displaySmall = SeniorTypography.displaySmall,
            headlineLarge = SeniorTypography.headlineLarge,
            headlineMedium = SeniorTypography.headlineMedium,
            headlineSmall = SeniorTypography.headlineSmall,
            titleLarge = SeniorTypography.titleLarge,
            titleMedium = SeniorTypography.titleMedium,
            titleSmall = SeniorTypography.titleSmall,
            bodyLarge = SeniorTypography.bodyLarge,
            bodyMedium = SeniorTypography.bodyMedium,
            bodySmall = SeniorTypography.bodySmall,
            labelLarge = SeniorTypography.labelLarge,
            labelMedium = SeniorTypography.labelMedium,
            labelSmall = SeniorTypography.labelSmall
        )
    } else {
        Typography
    }

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalColorVisionMode provides colorVisionMode
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = chosenTypography,
            content = content
        )
    }
}

