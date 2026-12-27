package com.stillora.camera.ui.theme

import android.app.Activity
import android.content.Context
import android.view.View
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.stillora.camera.ui.theme.StilloraColors

private val DarkColorScheme = darkColorScheme(
    primary = StilloraColors.Accent,
    primaryContainer = StilloraColors.AccentVariant,
    secondary = StilloraColors.WarmSurface,
    secondaryContainer = StilloraColors.WarmSurfaceVariant,
    tertiary = StilloraColors.AccentMuted,
    tertiaryContainer = StilloraColors.AccentMuted.copy(alpha = 0.3f),
    surface = StilloraColors.Surface,
    surfaceVariant = StilloraColors.SurfaceVariant,
    surfaceContainerHighest = StilloraColors.SurfaceElevated,
    background = StilloraColors.Surface,
    onPrimary = StilloraColors.AccentOnSurface,
    onPrimaryContainer = StilloraColors.AccentOnSurface,
    onSecondary = StilloraColors.OnSurface,
    onSecondaryContainer = StilloraColors.OnSurface,
    onTertiary = StilloraColors.AccentOnSurface,
    onTertiaryContainer = StilloraColors.OnSurface,
    onSurface = StilloraColors.OnSurface,
    onSurfaceVariant = StilloraColors.OnSurfaceVariant,
    onBackground = StilloraColors.OnSurface,
    outline = StilloraColors.Border,
    outlineVariant = StilloraColors.BorderSubtle,
    inverseSurface = StilloraColors.Light.Surface,
    inverseOnSurface = StilloraColors.Light.OnSurface,
    inversePrimary = StilloraColors.Light.Accent,
    shadow = Color.Black,
    scrim = Color.Black,
    surfaceTint = StilloraColors.Accent,
)

private val LightColorScheme = lightColorScheme(
    primary = StilloraColors.Light.Accent,
    primaryContainer = StilloraColors.Light.AccentVariant.copy(alpha = 0.2f),
    secondary = StilloraColors.Light.WarmSurface,
    secondaryContainer = StilloraColors.Light.WarmSurfaceVariant,
    tertiary = StilloraColors.Light.AccentMuted,
    tertiaryContainer = StilloraColors.Light.AccentMuted.copy(alpha = 0.3f),
    surface = StilloraColors.Light.Surface,
    surfaceVariant = StilloraColors.Light.SurfaceVariant,
    surfaceContainerHighest = StilloraColors.Light.SurfaceElevated,
    background = StilloraColors.Light.Surface,
    onPrimary = StilloraColors.Light.AccentOnSurface,
    onPrimaryContainer = StilloraColors.Light.OnSurface,
    onSecondary = StilloraColors.Light.OnSurface,
    onSecondaryContainer = StilloraColors.Light.OnSurface,
    onTertiary = StilloraColors.Light.AccentOnSurface,
    onTertiaryContainer = StilloraColors.Light.OnSurface,
    onSurface = StilloraColors.Light.OnSurface,
    onSurfaceVariant = StilloraColors.Light.OnSurfaceVariant,
    onBackground = StilloraColors.Light.OnSurface,
    outline = StilloraColors.Light.Border,
    outlineVariant = StilloraColors.Light.BorderSubtle,
    inverseSurface = StilloraColors.Surface,
    inverseOnSurface = StilloraColors.OnSurface,
    inversePrimary = StilloraColors.Accent,
    shadow = Color.Black,
    scrim = Color.Black,
    surfaceTint = StilloraColors.Light.Accent,
)

@Composable
fun StilloraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    val context = LocalContext.current

    // Apply window status bar and navigation bar colors
    SideEffect {
        val activity = (context as? Activity) ?: return@SideEffect
        val window = activity.window
        val isDark = darkTheme

        // Set status bar color
        WindowCompat.setStatusBarColor(
            window,
            if (isDark) StilloraColors.Surface.toArgb() else StilloraColors.Light.Surface.toArgb()
        )

        // Set navigation bar color
        WindowCompat.setNavigationBarColor(
            window,
            if (isDark) StilloraColors.Surface.toArgb() else StilloraColors.Light.Surface.toArgb()
        )

        // Set light/dark status bar icons
        val decorView = window.decorView
        if (isDark) {
            decorView.systemUiVisibility = decorView.systemUiVisibility and (View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv())
            decorView.systemUiVisibility = decorView.systemUiVisibility and (View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv())
        } else {
            decorView.systemUiVisibility = decorView.systemUiVisibility or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            decorView.systemUiVisibility = decorView.systemUiVisibility or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = StilloraTypography,
        content = content
    )
}

// Helper to get current theme colors
@Composable
fun StilloraColors(): StilloraColorAccessor {
    val isDark = MaterialTheme.colorScheme.isDark
    return if (isDark) DarkStilloraColors else LightStilloraColors
}

interface StilloraColorAccessor {
    val surface: Color
    val surfaceVariant: Color
    val surfaceElevated: Color
    val warmSurface: Color
    val warmSurfaceVariant: Color
    val accent: Color
    val accentVariant: Color
    val accentMuted: Color
    val accentOnSurface: Color
    val onSurface: Color
    val onSurfaceVariant: Color
    val onSurfaceMuted: Color
    val onAccent: Color
    val border: Color
    val borderSubtle: Color
    val borderAccent: Color
    val success: Color
    val warning: Color
    val error: Color
    val info: Color
    val overlayLight: Color
    val overlayMedium: Color
    val overlayHeavy: Color
    val viewfinderOverlay: Color
    val gridLine: Color
    val crosshairLine: Color
    val levelIndicator: Color
    val focusPeaking: Color
}

object DarkStilloraColors : StilloraColorAccessor {
    override val surface: Color = StilloraColors.Surface
    override val surfaceVariant: Color = StilloraColors.SurfaceVariant
    override val surfaceElevated: Color = StilloraColors.SurfaceElevated
    override val warmSurface: Color = StilloraColors.WarmSurface
    override val warmSurfaceVariant: Color = StilloraColors.WarmSurfaceVariant
    override val accent: Color = StilloraColors.Accent
    override val accentVariant: Color = StilloraColors.AccentVariant
    override val accentMuted: Color = StilloraColors.AccentMuted
    override val accentOnSurface: Color = StilloraColors.AccentOnSurface
    override val onSurface: Color = StilloraColors.OnSurface
    override val onSurfaceVariant: Color = StilloraColors.OnSurfaceVariant
    override val onSurfaceMuted: Color = StilloraColors.OnSurfaceMuted
    override val onAccent: Color = StilloraColors.OnAccent
    override val border: Color = StilloraColors.Border
    override val borderSubtle: Color = StilloraColors.BorderSubtle
    override val borderAccent: Color = StilloraColors.BorderAccent
    override val success: Color = StilloraColors.Success
    override val warning: Color = StilloraColors.Warning
    override val error: Color = StilloraColors.Error
    override val info: Color = StilloraColors.Info
    override val overlayLight: Color = StilloraColors.OverlayLight
    override val overlayMedium: Color = StilloraColors.OverlayMedium
    override val overlayHeavy: Color = StilloraColors.OverlayHeavy
    override val viewfinderOverlay: Color = StilloraColors.ViewfinderOverlay
    override val gridLine: Color = StilloraColors.GridLine
    override val crosshairLine: Color = StilloraColors.CrosshairLine
    override val levelIndicator: Color = StilloraColors.LevelIndicator
    override val focusPeaking: Color = StilloraColors.FocusPeaking
}

object LightStilloraColors : StilloraColorAccessor {
    override val surface: Color = StilloraColors.Light.Surface
    override val surfaceVariant: Color = StilloraColors.Light.SurfaceVariant
    override val surfaceElevated: Color = StilloraColors.Light.SurfaceElevated
    override val warmSurface: Color = StilloraColors.Light.WarmSurface
    override val warmSurfaceVariant: Color = StilloraColors.Light.WarmSurfaceVariant
    override val accent: Color = StilloraColors.Light.Accent
    override val accentVariant: Color = StilloraColors.Light.AccentVariant
    override val accentMuted: Color = StilloraColors.Light.AccentMuted
    override val accentOnSurface: Color = StilloraColors.Light.AccentOnSurface
    override val onSurface: Color = StilloraColors.Light.OnSurface
    override val onSurfaceVariant: Color = StilloraColors.Light.OnSurfaceVariant
    override val onSurfaceMuted: Color = StilloraColors.Light.OnSurfaceMuted
    override val onAccent: Color = StilloraColors.Light.OnAccent
    override val border: Color = StilloraColors.Light.Border
    override val borderSubtle: Color = StilloraColors.Light.BorderSubtle
    override val borderAccent: Color = StilloraColors.Light.BorderAccent
    override val success: Color = StilloraColors.Success
    override val warning: Color = StilloraColors.Warning
    override val error: Color = StilloraColors.Error
    override val info: Color = StilloraColors.Info
    override val overlayLight: Color = StilloraColors.OverlayLight
    override val overlayMedium: Color = StilloraColors.OverlayMedium
    override val overlayHeavy: Color = StilloraColors.OverlayHeavy
    override val viewfinderOverlay: Color = StilloraColors.ViewfinderOverlay
    override val gridLine: Color = StilloraColors.GridLine
    override val crosshairLine: Color = StilloraColors.CrosshairLine
    override val levelIndicator: Color = StilloraColors.LevelIndicator
    override val focusPeaking: Color = StilloraColors.FocusPeaking
}

import android.view.View