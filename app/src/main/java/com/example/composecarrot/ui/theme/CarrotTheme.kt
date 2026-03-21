package com.example.composecarrot.ui.theme

import androidx.compose.runtime.Composable

object CarrotTheme {
    val typography: CarrotTypography
        @Composable
        get() = LocalCarrotTypography.current
    val color: CarrotColor
        @Composable get() = LocalCarrotColor.current
}
