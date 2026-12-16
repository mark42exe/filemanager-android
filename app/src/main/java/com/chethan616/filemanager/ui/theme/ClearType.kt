package com.chethan616.filemanager.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object ClearType {
    private val jakarta = FontFamily(
        androidx.compose.ui.text.font.Font(R.font.jakarta_regular, FontWeight.Normal),
        androidx.compose.ui.text.font.Font(R.font.jakarta_medium, FontWeight.Medium),
        androidx.compose.ui.text.font.Font(R.font.jakarta_semibold, FontWeight.SemiBold),
        androidx.compose.ui.text.font.Font(R.font.jakarta_bold, FontWeight.Bold)
    )

    private val fraunces = FontFamily(
        androidx.compose.ui.text.font.Font(R.font.fraunces_regular, FontWeight.Normal),
        androidx.compose.ui.text.font.Font(R.font.fraunces_medium, FontWeight.Medium),
        androidx.compose.ui.text.font.Font(R.font.fraunces_semibold, FontWeight.SemiBold),
        androidx.compose.ui.text.font.Font(R.font.fraunces_bold, FontWeight.Bold)
    )

    val Hero = TextStyle(
        fontFamily = fraunces,
        fontWeight = FontWeight.Bold,
        fontSize = 48.sp,
        lineHeight = 56.sp,
        letterSpacing = -0.5.sp
    )

    val Display = TextStyle(
        fontFamily = fraunces,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = -0.3.sp
    )

    val Headline = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp
    )

    val Title = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 30.sp,
        letterSpacing = 0.sp
    )

    val BodyStrong = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 24.sp,
        letterSpacing = -0.2.sp
    )

    val Body = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 24.sp,
        letterSpacing = -0.2.sp
    )

    val Label = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    )

    val Caption = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp
    )

    val Eyebrow = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 1.5.sp
    )

    val DeskTitle = TextStyle(
        fontFamily = fraunces,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = -0.2.sp
    )

    val ToolsTitle = TextStyle(
        fontFamily = fraunces,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = -0.3.sp
    )

    val ToolWord = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 24.sp,
        letterSpacing = -0.2.sp
    )

    val SerifWord = TextStyle(
        fontFamily = fraunces,
        fontWeight = FontWeight.Medium,
        fontSize = 17.sp,
        lineHeight = 24.sp,
        letterSpacing = -0.2.sp
    )

    val DotTitle = TextStyle(
        fontFamily = jakarta,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    )
}

val ClearTypography = Typography(
    displayLarge = ClearType.Hero,
    displayMedium = ClearType.Display,
    displaySmall = ClearType.Headline,
    headlineLarge = ClearType.Headline,
    headlineMedium = ClearType.Title,
    headlineSmall = ClearType.BodyStrong,
    titleLarge = ClearType.Title,
    titleMedium = ClearType.BodyStrong,
    titleSmall = ClearType.Label,
    bodyLarge = ClearType.Body,
    bodyMedium = ClearType.Body,
    bodySmall = ClearType.Caption,
    labelLarge = ClearType.BodyStrong,
    labelMedium = ClearType.Label,
    labelSmall = ClearType.Caption
)

@Composable
fun rememberGlassInk(
    fallback: Color = clearTheme().colors.ink
): Color {
    val theme = clearTheme()
    return if (theme.isDark) Color.White else Color.Black
}