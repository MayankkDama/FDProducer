package com.fd.producer.common.ui.theme

import android.app.Activity
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext

/**
 * Light color scheme for Field Direct Producer.
 */
private val LightColorScheme = lightColorScheme(
    primary = FieldDirectColors.Primary,
    onPrimary = FieldDirectColors.OnPrimary,
    primaryContainer = FieldDirectColors.PrimaryLight,
    onPrimaryContainer = FieldDirectColors.OnPrimary,

    secondary = FieldDirectColors.Secondary,
    onSecondary = FieldDirectColors.OnSecondary,
    secondaryContainer = FieldDirectColors.SecondaryLight,
    onSecondaryContainer = FieldDirectColors.OnSecondary,

    tertiary = FieldDirectColors.Tertiary,
    onTertiary = FieldDirectColors.OnTertiary,
    tertiaryContainer = FieldDirectColors.TertiaryDark,
    onTertiaryContainer = FieldDirectColors.OnTertiary,

    error = FieldDirectColors.Error,
    onError = FieldDirectColors.OnError,
    errorContainer = FieldDirectColors.ErrorDark,
    onErrorContainer = FieldDirectColors.OnError,

    background = FieldDirectColors.Background,
    onBackground = FieldDirectColors.OnBackground,
    surface = FieldDirectColors.Surface,
    onSurface = FieldDirectColors.OnSurface,
    surfaceVariant = FieldDirectColors.SurfaceVariant,
    onSurfaceVariant = FieldDirectColors.OnSurfaceVariant,

    outline = FieldDirectColors.Outline,
    outlineVariant = FieldDirectColors.OutlineVariant,

    scrim = FieldDirectColors.ScrimDark,
    inverseSurface = FieldDirectColors.Primary,
    inverseOnSurface = FieldDirectColors.OnPrimary,
    inversePrimary = FieldDirectColors.SecondaryLight,
    surfaceTint = FieldDirectColors.Primary,
)

/**
 * Dark color scheme (optional - app doesn't currently have dark mode).
 * Keeping the same primary brand colors for consistency
 */
private val DarkColorScheme = darkColorScheme(
    primary = FieldDirectColors.Primary,
    onPrimary = FieldDirectColors.OnPrimary,
    primaryContainer = FieldDirectColors.PrimaryDark,
    onPrimaryContainer = FieldDirectColors.OnPrimary,

    secondary = FieldDirectColors.Secondary,
    onSecondary = FieldDirectColors.OnSecondary,
    secondaryContainer = FieldDirectColors.SecondaryDark,
    onSecondaryContainer = FieldDirectColors.OnSecondary,

    tertiary = FieldDirectColors.Tertiary,
    onTertiary = FieldDirectColors.OnTertiary,
    tertiaryContainer = FieldDirectColors.TertiaryDark,
    onTertiaryContainer = FieldDirectColors.OnTertiary,

    error = FieldDirectColors.Error,
    onError = FieldDirectColors.OnError,
    errorContainer = FieldDirectColors.ErrorDark,
    onErrorContainer = FieldDirectColors.OnError,

    background = FieldDirectColors.PrimaryDark,
    onBackground = FieldDirectColors.OnPrimary,
    surface = FieldDirectColors.Primary,
    onSurface = FieldDirectColors.OnPrimary,
    surfaceVariant = FieldDirectColors.SurfaceVariant,
    onSurfaceVariant = FieldDirectColors.OnSurfaceVariant,

    outline = FieldDirectColors.Outline,
    outlineVariant = FieldDirectColors.OutlineVariant,
    scrim = FieldDirectColors.ScrimDark,
    inverseSurface = FieldDirectColors.Background,
    inverseOnSurface = FieldDirectColors.OnBackground,
    inversePrimary = FieldDirectColors.SecondaryLight,
    surfaceTint = FieldDirectColors.Primary,
)

/**
 * Extended colors not covered by Material3.
 */
data class ExtendedColors(
    val disabled: Color,
    val disabledText: Color,
    val loaderBackground: Color,
    val divider: Color,
    val statusSuccess: Color,
    val statusError: Color,
    val statusWarning: Color,
    val statusInfo: Color,
    val statusOnline: Color,
    val scrimLight: Color,
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        disabled = FieldDirectColors.Disabled,
        disabledText = FieldDirectColors.DisabledText,
        loaderBackground = FieldDirectColors.LoaderBackground,
        divider = FieldDirectColors.Divider,
        statusSuccess = FieldDirectColors.StatusSuccess,
        statusError = FieldDirectColors.StatusError,
        statusWarning = FieldDirectColors.StatusWarning,
        statusInfo = FieldDirectColors.StatusInfo,
        statusOnline = FieldDirectColors.StatusOnline,
        scrimLight = FieldDirectColors.Scrim,
    )
}

/**
 * Main theme composable for Field Direct Producer.
 */
@Composable
fun FieldDirectTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val extendedColors = ExtendedColors(
        disabled = FieldDirectColors.Disabled,
        disabledText = FieldDirectColors.DisabledText,
        loaderBackground = FieldDirectColors.LoaderBackground,
        divider = FieldDirectColors.Divider,
        statusSuccess = FieldDirectColors.StatusSuccess,
        statusError = FieldDirectColors.StatusError,
        statusWarning = FieldDirectColors.StatusWarning,
        statusInfo = FieldDirectColors.StatusInfo,
        statusOnline = FieldDirectColors.StatusOnline,
        scrimLight = FieldDirectColors.Scrim,
    )

    ChangeSystemBarsTheme(lightTheme = !darkTheme)

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = shapes,
            content = content,
        )
    }
}

/**
 * Access extended colors from composables.
 */
object FieldDirectThemeColors {
    val colors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}

@Composable
fun ChangeSystemBarsTheme(lightTheme: Boolean) {
    val context = LocalContext.current
    val barColor = Color.Transparent.toArgb()

    LaunchedEffect(key1 = lightTheme) {
        if (context is Activity) {
            (context as ComponentActivity).let { activity ->
                if (lightTheme) {
                    activity.enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            barColor,
                            barColor,
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            barColor,
                            barColor,
                        ),
                    )
                } else {
                    activity.enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(
                            barColor,
                        ),
                        navigationBarStyle = SystemBarStyle.dark(
                            barColor,
                        ),
                    )
                }
            }
        }
    }
}
