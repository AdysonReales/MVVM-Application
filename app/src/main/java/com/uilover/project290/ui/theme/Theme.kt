package com.uilover.project290.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val FinancialClarityColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    secondary = Secondary,
    onSecondary = OnPrimary,
    background = Surface,
    onBackground = OnSurface,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,
    outline = Outline,
    error = Error,
    onError = OnPrimary
)

object FinancialClarityThemeDefaults{
    val success: Color = Success
    val error: Color = Error
    val chartBarInactive: Color = ChartBarInactive
}

@Composable
fun FinancialClarityTheme(
    content: @Composable () -> Unit
){
    MaterialTheme(
        colorScheme = FinancialClarityColorScheme,
        typography = Typography,
        content = content
    )
}