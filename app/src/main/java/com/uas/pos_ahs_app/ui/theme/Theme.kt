package com.uas.pos_ahs_app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = Blue40,
    onPrimary = Grey99,
    primaryContainer = Blue90,
    onPrimaryContainer = Blue10,
    secondary = BlueGrey40,
    onSecondary = Grey99,
    secondaryContainer = BlueGrey90,
    onSecondaryContainer = BlueGrey10,
    tertiary = Cyan40,
    onTertiary = Grey99,
    tertiaryContainer = Cyan90,
    onTertiaryContainer = Cyan10,
    error = Red40,
    onError = Grey99,
    errorContainer = Red90,
    onErrorContainer = Red10,
    background = BlueGrey99,
    onBackground = Grey10,
    surface = BlueGrey99,
    onSurface = Grey10,
    surfaceVariant = BlueGrey95,
    onSurfaceVariant = BlueGrey30
)

private val DarkColorScheme = darkColorScheme(
    primary = Blue40,
    onPrimary = Grey99,
    primaryContainer = Blue20,
    onPrimaryContainer = Blue80,
    secondary = BlueGrey40,
    onSecondary = Grey99,
    secondaryContainer = BlueGrey20,
    onSecondaryContainer = BlueGrey80,
    tertiary = Cyan40,
    onTertiary = Grey99,
    tertiaryContainer = Cyan20,
    onTertiaryContainer = Cyan80,
    error = Red80,
    onError = Red20,
    errorContainer = Red20,
    onErrorContainer = Red80,
    background = Grey10,
    onBackground = Grey90,
    surface = Grey15,
    onSurface = Grey90,
    surfaceVariant = Grey20,
    onSurfaceVariant = BlueGrey80,
    inverseSurface = Grey90,
    inverseOnSurface = Grey10
)

@Composable
fun PosAhsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
