package com.stillora.camera.ui.theme

import androidx.compose.ui.graphics.Color

// Stillora Design System - Deep charcoal and near-black surfaces with warm accents
object StilloraColors {
    // Primary - Deep charcoal / near-black surfaces
    val Surface = Color(0xFF0D0D0D)
    val SurfaceVariant = Color(0xFF1A1A1A)
    val SurfaceElevated = Color(0xFF242424)

    // Secondary - Warm neutral surfaces
    val WarmSurface = Color(0xFF1F1B18)
    val WarmSurfaceVariant = Color(0xFF2A2420)

    // Accent - Warm amber/gold for photography feel
    val Accent = Color(0xFFD4A843)
    val AccentVariant = Color(0xFFB89038)
    val AccentMuted = Color(0xFF8B6D2E)
    val AccentOnSurface = Color(0xFF0D0D0D)

    // Text
    val OnSurface = Color(0xFFFFFFFF)
    val OnSurfaceVariant = Color(0xFFB0A8A0)
    val OnSurfaceMuted = Color(0xFF7A726A)
    val OnAccent = Color(0xFF0D0D0D)

    // Borders
    val Border = Color(0xFF33302C)
    val BorderSubtle = Color(0xFF242424)
    val BorderAccent = Color(0xFFD4A843)

    // Status
    val Success = Color(0xFF4CAF50)
    val Warning = Color(0xFFFFB74D)
    val Error = Color(0xFFEF5350)
    val Info = Color(0xFF64B5F6)

    // Overlay
    val OverlayLight = Color(0x80000000)
    val OverlayMedium = Color(0xBF000000)
    val OverlayHeavy = Color(0xE6000000)

    // Photography specific
    val ViewfinderOverlay = Color(0xCC000000)
    val GridLine = Color(0x80FFFFFF)
    val CrosshairLine = Color(0xB3FFFFFF)
    val LevelIndicator = Color(0xFFD4A843)
    val FocusPeaking = Color(0xFFFFD700)

    // Light theme variants (for system light mode support)
    object Light {
        val Surface = Color(0xFFFAF8F5)
        val SurfaceVariant = Color(0xFFF0ECE6)
        val SurfaceElevated = Color(0xFFFFFFFF)
        val WarmSurface = Color(0xFFF5F0EA)
        val WarmSurfaceVariant = Color(0xFFE8E0D6)
        val Accent = Color(0xFFB8860B)
        val AccentVariant = Color(0xFF9A720A)
        val AccentMuted = Color(0xFF8B6D2E)
        val AccentOnSurface = Color(0xFFFFFFFF)
        val OnSurface = Color(0xFF1A1816)
        val OnSurfaceVariant = Color(0xFF5A544E)
        val OnSurfaceMuted = Color(0xFF8A827A)
        val OnAccent = Color(0xFFFFFFFF)
        val Border = Color(0xFFD8D0C6)
        val BorderSubtle = Color(0xFFE8E0D6)
        val BorderAccent = Color(0xFFB8860B)
    }
}