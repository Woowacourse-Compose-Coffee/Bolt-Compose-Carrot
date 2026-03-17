package com.example.composecarrot.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.composecarrot.R

val LocalCarrotTypography = staticCompositionLocalOf { CarrotTypography() }

object CarrotTheme {
    val typography: CarrotTypography
        @Composable
        get() = LocalCarrotTypography.current
}

private val pretendardFontFamily = FontFamily(
Font(R.font.pretendard_black, FontWeight.Black),
Font(R.font.pretendard_bold, FontWeight.Bold),
Font(R.font.pretendard_thin, FontWeight.Thin),
Font(R.font.pretendard_light, FontWeight.Light),
Font(R.font.pretendard_medium, FontWeight.Medium),
Font(R.font.pretendard_regular, FontWeight.Normal),
Font(R.font.pretendard_semibold, FontWeight.SemiBold),
Font(R.font.pretendard_extrabold, FontWeight.ExtraBold),
Font(R.font.pretendard_extralight, FontWeight.ExtraLight),
)

private fun defaultTextStyle(
    fontFamily: FontFamily = pretendardFontFamily,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontWeight: FontWeight = FontWeight.Medium,
    lineHeight: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = 0.sp,
): TextStyle = TextStyle(
    fontFamily = fontFamily,
    fontSize = fontSize,
    fontWeight = fontWeight,
    lineHeight = lineHeight,
    letterSpacing = letterSpacing,
)

@Immutable
data class CarrotTypography(
    // Title
    val titleB25: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 25.sp,
    ),
    val titleExtb24: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.ExtraBold,
        fontSize = 24.sp,
        letterSpacing = (-1).sp,
    ),
    val titleB22: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        letterSpacing = (-0.44).sp,
    ),
    val titleB20: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        letterSpacing = (-0.4).sp,
    ),

    // Body
    val bodyB18: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
    ),
    val bodyB18_072: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        letterSpacing = (-0.72).sp,
    ),
    val bodyB18_144: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        letterSpacing = (-1.44).sp,
    ),
    val bodyMd18_03: TextStyle = defaultTextStyle(
        fontSize = 18.sp,
        letterSpacing = (-0.3).sp,
    ),
    val bodyB17: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 17.sp,
    ),
    val bodySb17_08: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        letterSpacing = (-0.8).sp,
    ),
    val bodyMd17: TextStyle = defaultTextStyle(
        fontSize = 17.sp,
    ),
    val bodyMd17_017: TextStyle = defaultTextStyle(
        fontSize = 17.sp,
        letterSpacing = 0.17.sp,
    ),
    val bodyB16_07: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        letterSpacing = (-0.7).sp,
    ),
    val bodyB16_08: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        letterSpacing = (-0.8).sp,
    ),
    val bodyMd16_07: TextStyle = defaultTextStyle(
        fontSize = 16.sp,
        letterSpacing = (-0.7).sp,
    ),
    val bodyExtb15: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.ExtraBold,
        fontSize = 15.sp,
    ),
    val bodyBla15_03: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Black,
        fontSize = 15.sp,
        letterSpacing = (-0.3).sp,
    ),
    val bodyBla15_06: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Black,
        fontSize = 15.sp,
        letterSpacing = (-0.6).sp,
    ),
    val bodyMd15: TextStyle = defaultTextStyle(
        fontSize = 15.sp,
    ),
    val bodyMd15_05: TextStyle = defaultTextStyle(
        fontSize = 15.sp,
        letterSpacing = (-0.5).sp,
    ),
    val bodyExtb14_014: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.ExtraBold,
        fontSize = 14.sp,
        letterSpacing = (-0.14).sp,
    ),
    val bodyB14: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
    ),
    val bodySb14: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
    ),
    val bodySb14_028: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 22.sp,
        letterSpacing = (-0.28).sp,
    ),
    val bodyMd14: TextStyle = defaultTextStyle(
        fontSize = 14.sp,
    ),
    val bodyMd14_20: TextStyle = defaultTextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    val bodyMd14_03: TextStyle = defaultTextStyle(
        fontSize = 14.sp,
        letterSpacing = (-0.3).sp,
    ),
    val bodyMd14_028: TextStyle = defaultTextStyle(
        fontSize = 14.sp,
        letterSpacing = (-0.28).sp,
    ),
    val bodyR14: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),
    val bodyMd13_013: TextStyle = defaultTextStyle(
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = (-0.13).sp,
    ),

    // Caption
    val captionMd14_028: TextStyle = defaultTextStyle(
        fontSize = 14.sp,
        letterSpacing = (-0.28).sp,
    ),
    val captionR13: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
    ),
    val captionMd12: TextStyle = defaultTextStyle(
        fontSize = 12.sp,
    ),
    val captionB11: TextStyle = defaultTextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
    ),
    val captionMd11: TextStyle = defaultTextStyle(
        fontSize = 11.sp,
    ),
)
