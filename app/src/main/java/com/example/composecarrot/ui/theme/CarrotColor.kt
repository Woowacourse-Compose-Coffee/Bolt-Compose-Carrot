package com.example.composecarrot.ui.theme

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

data class CarrotColor(
    val white: Color = White,
    val gray1: Color = Gray1,
    val gray2: Color = Gray2,
    val gray3: Color = Gray3,
    val gray4: Color = Gray4,
    val gray5: Color = Gray5,
    val gray6: Color = Gray6,
    val gray7: Color = Gray7,
    val gray8: Color = Gray8,
    val black: Color = Black,
    val transparency70: Color = Transparency70,
    val transparency20: Color = Transparency20,
    val orange1: Color = Orange1,
    val orange2: Color = Orange2,
    val orange3: Color = Orange3,
    val green: Color = Green,
)

val LocalCarrotColor = compositionLocalOf { CarrotColor() }