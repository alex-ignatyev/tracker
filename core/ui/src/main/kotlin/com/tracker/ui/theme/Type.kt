package com.tracker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import ru.mikhailgorbach.res.R as coreR

val montserratFamily = FontFamily(
    Font(coreR.font.montserrat_black, FontWeight.Black),
    Font(coreR.font.montserrat_black_italic, FontWeight.Black, FontStyle.Italic),
    Font(coreR.font.montserrat_bold, FontWeight.Bold),
    Font(coreR.font.montserrat_bold_italic, FontWeight.Bold, FontStyle.Italic),
    Font(coreR.font.montserrat_extra_bold, FontWeight.ExtraBold),
    Font(coreR.font.montserrat_extra_bold_italic, FontWeight.ExtraBold, FontStyle.Italic),
    Font(coreR.font.montserrat_extra_light, FontWeight.ExtraLight),
    Font(coreR.font.montserrat_extra_light_italic, FontWeight.ExtraLight, FontStyle.Italic),
    Font(coreR.font.montserrat_italic, FontWeight.Normal, FontStyle.Italic),
    Font(coreR.font.montserrat_light, FontWeight.Light),
    Font(coreR.font.montserrat_light_italic, FontWeight.Light, FontStyle.Italic),
    Font(coreR.font.montserrat_medium, FontWeight.Medium),
    Font(coreR.font.montserrat_medium_italic, FontWeight.Medium, FontStyle.Italic),
    Font(coreR.font.montserrat_regular, FontWeight.Normal),
    Font(coreR.font.montserrat_semi_bold, FontWeight.SemiBold),
    Font(coreR.font.montserrat_semi_bold_italic, FontWeight.SemiBold, FontStyle.Italic),
    Font(coreR.font.montserrat_thin, FontWeight.Thin),
    Font(coreR.font.montserrat_thin_italic, FontWeight.Thin, FontStyle.Italic),
)

val Typography = Typography(
    titleSmall = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 26.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 18.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    titleLarge = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 26.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    labelSmall = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    labelMedium = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    labelLarge = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    displaySmall = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    displayMedium = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    displayLarge = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    headlineSmall = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    headlineMedium = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    headlineLarge = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    bodySmall = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    bodyMedium = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = TextUnit.Unspecified
    ),
    bodyLarge = TextStyle(
        fontFamily = montserratFamily,
        color = MainWhite,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = TextUnit.Unspecified
    )
)
