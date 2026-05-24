package com.kazanamazim.pro.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// ── Light Theme Colors ──
// Clean, warm whites with teal/cyan accents - professional and calming
val LightPrimary = Color(0xFF0D7377)          // Deep teal
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFB2DFDB) // Soft mint
val LightOnPrimaryContainer = Color(0xFF00332E)
val LightSecondary = Color(0xFF14919B)         // Lighter teal
val LightOnSecondary = Color(0xFFFFFFFF)
val LightSecondaryContainer = Color(0xFFE0F7FA) // Very light cyan
val LightOnSecondaryContainer = Color(0xFF002022)
val LightBackground = Color(0xFFFAFDFD)        // Off-white with slight cool tint
val LightOnBackground = Color(0xFF1A1C1E)
val LightSurface = Color(0xFFFFFFFF)
val LightOnSurface = Color(0xFF1A1C1E)
val LightSurfaceVariant = Color(0xFFE8F5F2)    // Soft green-white
val LightOnSurfaceVariant = Color(0xFF3F4946)
val LightError = Color(0xFFD32F2F)
val LightOnError = Color(0xFFFFFFFF)
val LightOutline = Color(0xFFB0BEC5)

// ── Dark Theme Colors ──
// Deep charcoal/slate with teal/cyan highlights - modern & easy on the eyes
val DarkPrimary = Color(0xFF4DD0E1)            // Bright cyan
val DarkOnPrimary = Color(0xFF00363D)
val DarkPrimaryContainer = Color(0xFF004F58)   // Deep teal
val DarkOnPrimaryContainer = Color(0xFFB2EBF2)
val DarkSecondary = Color(0xFF80CBC4)           // Muted teal
val DarkOnSecondary = Color(0xFF003735)
val DarkSecondaryContainer = Color(0xFF1A3C40)  // Dark green
val DarkOnSecondaryContainer = Color(0xFFB2DFDB)
val DarkBackground = Color(0xFF0F1416)          // Near-black with blue hint
val DarkOnBackground = Color(0xFFE1E3E5)
val DarkSurface = Color(0xFF1A1F22)             // Dark charcoal
val DarkOnSurface = Color(0xFFE1E3E5)
val DarkSurfaceVariant = Color(0xFF253337)       // Slightly lighter charcoal with teal
val DarkOnSurfaceVariant = Color(0xFFBEC9CC)
val DarkError = Color(0xFFEF9A9A)
val DarkOnError = Color(0xFF690005)
val DarkOutline = Color(0xFF546E7A)

val KazaLightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    error = LightError,
    onError = LightOnError,
    outline = LightOutline
)

val KazaDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    error = DarkError,
    onError = DarkOnError,
    outline = DarkOutline
)
