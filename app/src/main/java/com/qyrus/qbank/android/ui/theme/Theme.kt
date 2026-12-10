package com.qyrus.qbank.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val QBankDarkSurface = Color(0xFF101A14)

private val QBankLightColors = lightColorScheme(
    primary = QBankGreenPrimary,
    onPrimary = QBankOnPrimary,
    secondary = QBankLimeAccent,
    onSecondary = QBankTextPrimary,
    background = QBankSurface,
    surface = QBankSurface,
    surfaceVariant = QBankSurfaceDim,
    onBackground = QBankTextPrimary,
    onSurface = QBankTextPrimary,
    error = QBankError,
)

private val QBankDarkColors = darkColorScheme(
    primary = QBankLimeAccent,
    onPrimary = QBankTextPrimary,
    secondary = QBankGreenPrimary,
    background = QBankDarkSurface,
    surface = QBankDarkSurface,
    onBackground = QBankOnPrimary,
    onSurface = QBankOnPrimary,
    error = QBankError,
)

@Composable
fun QBankTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (darkTheme) QBankDarkColors else QBankLightColors
    MaterialTheme(
        colorScheme = colors,
        typography = QBankTypography,
        content = content,
    )
}
