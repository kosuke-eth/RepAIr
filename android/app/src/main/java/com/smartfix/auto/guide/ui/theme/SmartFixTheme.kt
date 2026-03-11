package com.smartfix.auto.guide.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val SmartFixWhite = Color(0xFFFFFFFF)
val SmartFixPrimary = Color(0xFF3B82F6)          // Blue (was Orange #FF6D00)
val SmartFixSecondary = Color(0xFF8B5CF6)        // Purple (was OrangeLight #FFAB40)
val SmartFixDangerRed = Color(0xFFD32F2F)        // Safety red - unchanged
val SmartFixWarningAmber = Color(0xFFFFA000)     // Safety amber - unchanged
val SmartFixBackground = Color(0xFF0A0F1A)       // Dark navy (was #1A1A1A)
val SmartFixSurface = Color(0xFF111827)           // Navy surface (was #2D2D2D)
val SmartFixSurfaceLight = Color(0xFF1E293B)     // Lighter navy surface
val SmartFixOverlayHighlight = Color(0x803B82F6) // Semi-transparent blue
val SmartFixTextSecondary = Color(0xFF94A3B8)    // Muted text
val SmartFixOrange = Color(0xFFFF6D00)           // Kept for CAUTION safety alerts only

private val SmartFixColorScheme = darkColorScheme(
    primary = SmartFixPrimary,
    onPrimary = SmartFixWhite,
    secondary = SmartFixSecondary,
    background = SmartFixBackground,
    surface = SmartFixSurface,
    onBackground = SmartFixWhite,
    onSurface = SmartFixWhite,
    error = SmartFixDangerRed
)

private val SmartFixTypography = Typography(
    headlineLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        color = SmartFixWhite
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        color = SmartFixWhite
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        color = SmartFixWhite
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = SmartFixWhite
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = SmartFixPrimary
    )
)

@Composable
fun SmartFixTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SmartFixColorScheme,
        typography = SmartFixTypography,
        content = content
    )
}
