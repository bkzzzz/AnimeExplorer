package com.bye7.animeexplorer.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

import com.bye7.animeexplorer.ui.theme.Typography as AppTypography

private val DarkColorScheme = darkColorScheme(
    primary      = Color(0xFFFFB74D),
    onPrimary    = Color(0xFF000000),
    secondary    = Color(0xFF5D4037),
    onSecondary  = Color(0xFF000000),
    background   = Color(0xFF2E1F1B),
    onBackground = Color(0xFFFFFFFF),
    surface       = Color(0xFF121212),
    onSurface     = Color(0xFFFFFFFF)
)

private val LightColorScheme = lightColorScheme(
    primary      = Color(0xFFFF6F00),
    onPrimary    = Color(0xFFFFFFFF),
    secondary    = Color(0xFF3E2723),
    onSecondary  = Color(0xFFFFFFFF),
    background   = Color(0xFFFFF3E0),
    onBackground = Color(0xFF000000),
    surface       = Color(0xFFFFFFFF),
    onSurface     = Color(0xFF000000)
)

@Composable
fun AnimeExplorerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontSize: String = "Medium",
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val ctx = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        }
        darkTheme -> DarkColorScheme
        else      -> LightColorScheme
    }

    val typography = when (fontSize) {
        "Small" -> AppTypography.copy(
            displayLarge = AppTypography.displayLarge.copy(fontSize = 24.sp),
            bodyLarge    = AppTypography.bodyLarge.copy(fontSize = 14.sp),
            titleMedium  = AppTypography.titleMedium.copy(fontSize = 16.sp)
        )
        "Large" -> AppTypography.copy(
            displayLarge = AppTypography.displayLarge.copy(fontSize = 32.sp),
            bodyLarge    = AppTypography.bodyLarge.copy(fontSize = 18.sp),
            titleMedium  = AppTypography.titleMedium.copy(fontSize = 20.sp)
        )
        else    -> AppTypography
    }

    MaterialTheme(
        colorScheme = colors,
        typography  = typography,
        content     = content
    )
}
