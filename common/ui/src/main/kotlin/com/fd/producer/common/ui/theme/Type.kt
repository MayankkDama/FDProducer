package com.fd.producer.common.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val appFontFamily = FontFamily.SansSerif

// use it for font properties like SP sizes
object FAFont {
    val sp_0_percentage = 0.sp
    val sp_1_percentage = 0.01.sp
    val sp_3_percentage = 0.03.sp
    val sp_10_percentage = 0.1.sp
    val sp_16_percentage = 0.16.sp
    val sp_19_percentage = 0.19.sp
    val sp_9 = 9.sp
    val sp_11 = 11.sp
    val sp_12 = 12.sp
    val sp_14 = 14.sp
    val sp_16 = 16.sp
    val sp_19 = 19.sp
    val sp_20 = 20.sp
    val sp_23 = 23.sp
    val sp_24 = 24.sp
    val sp_32 = 32.sp
    val sp_33 = 33.sp
    val sp_40 = 40.sp
    val sp_70 = 70.sp
    val sp_96 = 96.sp
}

val Typography = Typography(
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_33,
        fontFamily = appFontFamily,
        lineHeight = FAFont.sp_40,
    ),
    titleMedium = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_19,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_24,
    ),
    titleSmall = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_23,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_32,
    ),
    bodySmall = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_16,
        letterSpacing = FAFont.sp_10_percentage,
        lineHeight = FAFont.sp_24,
    ),
    bodyMedium = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_16,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_24,
    ),
    bodyLarge = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_19,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_24,
    ),
    labelMedium = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_14,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_20,
    ),
    labelLarge = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_14,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_20,
    ),
    labelSmall = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_11,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_16,
    ),
    headlineSmall = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = FAFont.sp_11,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_16,
    ),
    displaySmall = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_14,
        letterSpacing = FAFont.sp_3_percentage,
        lineHeight = FAFont.sp_16,
    ),
    displayMedium = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_19,
        letterSpacing = FAFont.sp_0_percentage,
        lineHeight = FAFont.sp_32,
    ),
    headlineMedium = TextStyle(
        fontFamily = appFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = FAFont.sp_9,
        letterSpacing = FAFont.sp_1_percentage,
        lineHeight = FAFont.sp_12,
    ),
)
