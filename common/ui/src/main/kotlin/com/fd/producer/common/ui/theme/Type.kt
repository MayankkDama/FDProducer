package com.fd.producer.common.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Font families for Field Direct Producer.
 * Using system default fonts. Can be replaced with Lato/Roboto when font files are added.
 *
 * To add custom fonts:
 * 1. Download Lato and Roboto from Google Fonts
 * 2. Place .ttf files in res/font/
 * 3. Create FontFamily references with Font() calls
 */
private val LatoFontFamily = FontFamily.Default
private val RobotoFontFamily = FontFamily.Default

/**
 * Font size constants for consistency.
 */
object FAFont {
    val sp_0_percentage = 0.sp
    val sp_1_percentage = 0.01.sp
    val sp_3_percentage = 0.03.sp
    val sp_10_percentage = 0.1.sp
    val sp_15_percentage = 0.15.sp
    val sp_16_percentage = 0.16.sp
    val sp_19_percentage = 0.19.sp
    val sp_25_percentage = 0.25.sp
    val sp_40_percentage = 0.4.sp
    val sp_50_percentage = 0.5.sp
    val sp_9 = 9.sp
    val sp_11 = 11.sp
    val sp_12 = 12.sp
    val sp_14 = 14.sp
    val sp_16 = 16.sp
    val sp_19 = 19.sp
    val sp_20 = 20.sp
    val sp_22 = 22.sp
    val sp_23 = 23.sp
    val sp_24 = 24.sp
    val sp_28 = 28.sp
    val sp_32 = 32.sp
    val sp_33 = 33.sp
    val sp_36 = 36.sp
    val sp_40 = 40.sp
    val sp_44 = 44.sp
    val sp_45 = 45.sp
    val sp_52 = 52.sp
    val sp_57 = 57.sp
    val sp_64 = 64.sp
    val sp_70 = 70.sp
    val sp_96 = 96.sp
}

/**
 * Field Direct Typography.
 * Based on Material3 type scale with Lato (body) and Roboto (headers)
 */
val Typography = Typography(
    // Display styles (large headers)
    displayLarge = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_57,
        lineHeight = FAFont.sp_64,
        letterSpacing = (-0.25).sp,
    ),
    displayMedium = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_45,
        lineHeight = FAFont.sp_52,
    ),
    displaySmall = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_36,
        lineHeight = FAFont.sp_44,
    ),

    // Headline styles (section headers)
    headlineLarge = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_32,
        lineHeight = FAFont.sp_40,
    ),
    headlineMedium = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_28,
        lineHeight = FAFont.sp_36,
    ),
    headlineSmall = TextStyle(
        fontFamily = RobotoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_24,
        lineHeight = FAFont.sp_32,
    ),

    // Title styles (card titles, list headers)
    titleLarge = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_22,
        lineHeight = FAFont.sp_28,
    ),
    titleMedium = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_16,
        lineHeight = FAFont.sp_24,
        letterSpacing = FAFont.sp_15_percentage,
    ),
    titleSmall = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = FAFont.sp_14,
        lineHeight = FAFont.sp_20,
        letterSpacing = FAFont.sp_10_percentage,
    ),

    // Body styles (main content)
    bodyLarge = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_16,
        lineHeight = FAFont.sp_24,
        letterSpacing = FAFont.sp_50_percentage,
    ),
    bodyMedium = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_14,
        lineHeight = FAFont.sp_20,
        letterSpacing = FAFont.sp_25_percentage,
    ),
    bodySmall = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_12,
        lineHeight = FAFont.sp_16,
        letterSpacing = FAFont.sp_40_percentage,
    ),

    // Label styles (buttons, tabs, captions)
    labelLarge = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = FAFont.sp_14,
        lineHeight = FAFont.sp_20,
        letterSpacing = FAFont.sp_10_percentage,
    ),
    labelMedium = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = FAFont.sp_12,
        lineHeight = FAFont.sp_16,
        letterSpacing = FAFont.sp_50_percentage,
    ),
    labelSmall = TextStyle(
        fontFamily = LatoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = FAFont.sp_11,
        lineHeight = FAFont.sp_16,
        letterSpacing = FAFont.sp_50_percentage,
    ),
)
