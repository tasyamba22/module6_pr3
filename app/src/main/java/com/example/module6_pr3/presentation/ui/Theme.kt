package com.example.module6_pr3.presentation.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val YellowColorScheme = lightColorScheme(
    primary = Color(0xFFFFE448),        // Желтый
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFE448),
    onPrimaryContainer = Color(0xFF3E2723),
    secondary = Color(0xFFFFD54F),
    onSecondary = Color(0xFF3E2723),
    secondaryContainer = Color(0xFFFFFFFF),
    onSecondaryContainer = Color(0xFF3E2723),
    tertiary = Color(0xFFFFB300),
    onTertiary = Color.White,
    background = Color(0xFFFFFDE7),
    onBackground = Color(0xFF4E342E),
    surface = Color(0xFFFFF8E1),
    onSurface = Color(0xFF4E342E),
    error = Color(0xFFD53434),
    onError = Color.White
)

@Composable
fun AuthTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme =  YellowColorScheme ,
        content = content
    )
}