package com.nutricore.app.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary          = Green600,
    onPrimary        = androidx.compose.ui.graphics.Color.White,
    primaryContainer = Green50,
    secondary        = Teal600,
    tertiary         = Amber600,
    surface          = NeutralSurface,
    outline          = NeutralOutline,
    error            = Red600,
)

private val DarkColorScheme = darkColorScheme(
    primary   = Green400,
    secondary = Teal400,
    tertiary  = Amber400,
    error     = Red400,
)

@Composable
fun NutriCoreTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else      -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content,
    )
}
