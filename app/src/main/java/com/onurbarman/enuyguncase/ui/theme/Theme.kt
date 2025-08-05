package com.onurbarman.enuyguncase.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = EnuygunPrimary,
    onPrimary = EnuygunOnPrimary,
    primaryContainer = EnuygunPrimaryVariant,
    secondary = EnuygunSecondary,
    onSecondary = EnuygunOnSecondary,
    background = EnuygunBackground,
    onBackground = EnuygunOnBackground,
    surface = EnuygunSurface,
    onSurface = EnuygunOnSurface,
    error = EnuygunError
)

private val LightColorScheme = lightColorScheme(
    primary = EnuygunPrimary,
    onPrimary = EnuygunOnPrimary,
    primaryContainer = EnuygunPrimaryVariant,
    secondary = EnuygunSecondary,
    onSecondary = EnuygunOnSecondary,
    background = EnuygunBackground,
    onBackground = EnuygunOnBackground,
    surface = EnuygunSurface,
    onSurface = EnuygunOnSurface,
    error = EnuygunError
)

@Composable
fun EnUygunCaseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}