package com.fd.producer.common.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Field Direct Producer color palette.
 * Extracted from Xamarin App.xaml.cs.
 */
object FieldDirectColors {

    // ===== PRIMARY COLORS =====
    /** Main brand color - Used for buttons, headers, primary actions. */
    val Primary = Color(0xFF0A384A)

    /** Darker shade of primary - Status bar, pressed states. */
    val PrimaryDark = Color(0xFF022D3A)

    /** Lighter shade - App bar background, navigation. */
    val PrimaryLight = Color(0xFF314A55)

    /** Text/icons on primary colored backgrounds. */
    val OnPrimary = Color(0xFFFFFFFF)

    // ===== SECONDARY COLORS =====
    /** Accent green - Success states, secondary actions. */
    val Secondary = Color(0xFF618021)

    /** Dark green variant. */
    val SecondaryDark = Color(0xFF29522E)

    /** Light green for highlights. */
    val SecondaryLight = Color(0xFF7A9C3A)

    /** Text/icons on secondary colored backgrounds. */
    val OnSecondary = Color(0xFFFFFFFF)

    // ===== TERTIARY COLORS =====
    /** Info blue - ETA badges, informational elements. */
    val Tertiary = Color(0xFF3887AB)

    /** Dark blue - Online status indicators. */
    val TertiaryDark = Color(0xFF213840)

    /** Text/icons on tertiary colored backgrounds. */
    val OnTertiary = Color(0xFFFFFFFF)

    // ===== ERROR COLORS =====
    /** Error red - Alerts, errors, warnings. */
    val Error = Color(0xFFEF4623)

    /** Darker error shade. */
    val ErrorDark = Color(0xFFC73A1D)

    /** Text/icons on error colored backgrounds. */
    val OnError = Color(0xFFFFFFFF)

    // ===== BACKGROUND & SURFACE =====
    /** Main screen background. */
    val Background = Color(0xFFFFFFFF)

    /** Text on background. */
    val OnBackground = Color(0xFF3F3F3F)

    /** Card/surface background. */
    val Surface = Color(0xFFFFFFFF)

    /** Primary text on surfaces. */
    val OnSurface = Color(0xFF546369)

    /** Alternate surface (cards with color). */
    val SurfaceVariant = Color(0xFF314A55)

    /** Secondary text, placeholders. */
    val OnSurfaceVariant = Color(0xFFA6A6A6)

    // ===== DISABLED STATES =====
    /** Disabled input background. */
    val Disabled = Color(0xFFEFEFEF)

    /** Disabled text color. */
    val DisabledText = Color(0xFFA6A6A6)

    /** Loader/progress background. */
    val LoaderBackground = Color(0xFFF3F3F3)

    // ===== OUTLINE & DIVIDERS =====
    /** Primary outline/border color. */
    val Outline = Color(0xFFC0C0C0)

    /** Secondary outline (darker). */
    val OutlineVariant = Color(0xFF4D4D4D)

    /** Divider lines. */
    val Divider = Color(0xFFC0C0C0)

    // ===== OVERLAY =====
    /** Semi-transparent overlay. */
    val Scrim = Color(0x4DFFFFFF)

    /** Dark scrim for modals. */
    val ScrimDark = Color(0x80000000)

    // ===== STATUS COLORS =====
    val StatusSuccess = Color(0xFF618021)
    val StatusError = Color(0xFFEF4623)
    val StatusWarning = Color(0xFFEF4623)
    val StatusInfo = Color(0xFF3887AB)
    val StatusOnline = Color(0xFF213840)
}

// Legacy color names for backward compatibility
val md_theme_light_primary = FieldDirectColors.Primary
val md_theme_light_onPrimary = FieldDirectColors.OnPrimary
val md_theme_light_primaryContainer = FieldDirectColors.PrimaryLight
val md_theme_light_onPrimaryContainer = FieldDirectColors.OnPrimary

val md_theme_light_secondary = FieldDirectColors.Secondary
val md_theme_light_onSecondary = FieldDirectColors.OnSecondary
val md_theme_light_secondaryContainer = FieldDirectColors.SecondaryLight
val md_theme_light_onSecondaryContainer = FieldDirectColors.OnSecondary

val md_theme_light_tertiary = FieldDirectColors.Tertiary
val md_theme_light_onTertiary = FieldDirectColors.OnTertiary
val md_theme_light_tertiaryContainer = FieldDirectColors.TertiaryDark
val md_theme_light_onTertiaryContainer = FieldDirectColors.OnTertiary

val md_theme_light_error = FieldDirectColors.Error
val md_theme_light_onError = FieldDirectColors.OnError
val md_theme_light_errorContainer = FieldDirectColors.ErrorDark
val md_theme_light_onErrorContainer = FieldDirectColors.OnError

val md_theme_light_background = FieldDirectColors.Background
val md_theme_light_onBackground = FieldDirectColors.OnBackground

val md_theme_light_surface = FieldDirectColors.Surface
val md_theme_light_onSurface = FieldDirectColors.OnSurface
val md_theme_light_surfaceVariant = FieldDirectColors.SurfaceVariant
val md_theme_light_onSurfaceVariant = FieldDirectColors.OnSurfaceVariant
val md_theme_light_inverseSurface = FieldDirectColors.Primary
val md_theme_light_inverseOnSurface = FieldDirectColors.OnPrimary
val md_theme_light_inversePrimary = FieldDirectColors.SecondaryLight
val md_theme_light_surfaceTint = FieldDirectColors.Primary
val md_theme_light_outline = FieldDirectColors.Outline
val md_theme_light_outlineVariant = FieldDirectColors.OutlineVariant
val md_theme_light_scrim = FieldDirectColors.ScrimDark

// Dark theme colors (keeping same brand colors for consistency)
val md_theme_dark_primary = FieldDirectColors.Primary
val md_theme_dark_onPrimary = FieldDirectColors.OnPrimary
val md_theme_dark_primaryContainer = FieldDirectColors.PrimaryDark
val md_theme_dark_onPrimaryContainer = FieldDirectColors.OnPrimary

val md_theme_dark_secondary = FieldDirectColors.Secondary
val md_theme_dark_onSecondary = FieldDirectColors.OnSecondary
val md_theme_dark_secondaryContainer = FieldDirectColors.SecondaryDark
val md_theme_dark_onSecondaryContainer = FieldDirectColors.OnSecondary

val md_theme_dark_tertiary = FieldDirectColors.Tertiary
val md_theme_dark_onTertiary = FieldDirectColors.OnTertiary
val md_theme_dark_tertiaryContainer = FieldDirectColors.TertiaryDark
val md_theme_dark_onTertiaryContainer = FieldDirectColors.OnTertiary

val md_theme_dark_error = FieldDirectColors.Error
val md_theme_dark_onError = FieldDirectColors.OnError
val md_theme_dark_errorContainer = FieldDirectColors.ErrorDark
val md_theme_dark_onErrorContainer = FieldDirectColors.OnError

val md_theme_dark_background = FieldDirectColors.PrimaryDark
val md_theme_dark_onBackground = FieldDirectColors.OnPrimary

val md_theme_dark_surface = FieldDirectColors.Primary
val md_theme_dark_onSurface = FieldDirectColors.OnPrimary
val md_theme_dark_surfaceVariant = FieldDirectColors.SurfaceVariant
val md_theme_dark_onSurfaceVariant = FieldDirectColors.OnSurfaceVariant
val md_theme_dark_inverseSurface = FieldDirectColors.Background
val md_theme_dark_inverseOnSurface = FieldDirectColors.OnBackground
val md_theme_dark_inversePrimary = FieldDirectColors.SecondaryLight
val md_theme_dark_surfaceTint = FieldDirectColors.Primary
val md_theme_dark_outline = FieldDirectColors.Outline
val md_theme_dark_outlineVariant = FieldDirectColors.OutlineVariant
val md_theme_dark_scrim = FieldDirectColors.ScrimDark
