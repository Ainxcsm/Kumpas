
package com.kumpas.mobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val KumpasColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    onPrimary = SurfaceWhite,
    secondary = Navy,
    background = BackgroundLight,
    surface = SurfaceWhite,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun KumpasTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KumpasColorScheme,
        content = content
    )
}
