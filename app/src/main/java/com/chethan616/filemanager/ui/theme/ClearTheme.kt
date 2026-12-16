package com.chethan616.filemanager.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent

object Candy {
    val Sky = Color(0xFF007AFF)
    val Tomato = Color(0xFFFF3B30)
    val Lemon = Color(0xFFFFCC00)
    val Mint = Color(0xFF34C759)
    val Lime = Color(0xFFA8E600)
    val Grape = Color(0xFFBF5AF2)
    val Bubblegum = Color(0xFFFF2D92)
    val Tangerine = Color(0xFFFF9500)

    private val all = listOf(Sky, Tomato, Lemon, Mint, Lime, Grape, Bubblegum, Tangerine)

    fun forBranch(index: Int): Color = all[index % all.size]
}

object ClearColor {
    val Ink = Color(0xFF1D1D1F)
    val InkSoft = Color(0xFF6E6E73)
    val InkFaint = Color(0xFF8E8E93)

    val InkDark = Color(0xFFF5F5F7)
    val InkSoftDark = Color(0xFF98989D)
    val InkFaintDark = Color(0xFF8E8E93)

    val Background = Color(0xFFF5F5F7)
    val BackgroundDark = Color(0xFF000000)

    val Surface = Color(0xFFFFFFFF)
    val SurfaceDark = Color(0xFF1C1C1E)

    val Separator = Color(0xFFD1D1D6)
    val SeparatorDark = Color(0xFF38383A)
}

enum class Tone {
    Paper, Lavender, Sage, Rose, Peach, Sky, Slate
}

@Immutable
data class CardTone(
    val gradient: List<Color>,
    val ink: Color,
    val accent: Color
)

object CardTones {
    private val tones = mapOf(
        Tone.Paper to CardTone(
            gradient = listOf(Color(0xFFFFFFFF), Color(0xFFF5F5F7)),
            ink = ClearColor.Ink,
            accent = Candy.Sky
        ),
        Tone.Lavender to CardTone(
            gradient = listOf(Color(0xFFF3E8FF), Color(0xFFE9D5FF)),
            ink = Color(0xFF4C1D95),
            accent = Candy.Grape
        ),
        Tone.Sage to CardTone(
            gradient = listOf(Color(0xFFECFDF5), Color(0xFFD1FAE5)),
            ink = Color(0xFF065F46),
            accent = Candy.Mint
        ),
        Tone.Rose to CardTone(
            gradient = listOf(Color(0xFFFFF1F2), Color(0xFFFFE4E6)),
            ink = Color(0xFF9F1239),
            accent = Candy.Bubblegum
        ),
        Tone.Peach to CardTone(
            gradient = listOf(Color(0xFFFFF7ED), Color(0xFFFFEDD5)),
            ink = Color(0xFF9A3412),
            accent = Candy.Tangerine
        ),
        Tone.Sky to CardTone(
            gradient = listOf(Color(0xFFEFF6FF), Color(0xFFDBEAFE)),
            ink = Color(0xFF1E40AF),
            accent = Candy.Sky
        ),
        Tone.Slate to CardTone(
            gradient = listOf(Color(0xFFF1F5F9), Color(0xFFE2E8F0)),
            ink = Color(0xFF1E293B),
            accent = Candy.Tomato
        )
    )

    private val tonesDark = mapOf(
        Tone.Paper to CardTone(
            gradient = listOf(Color(0xFF1C1C1E), Color(0xFF2C2C2E)),
            ink = ClearColor.InkDark,
            accent = Candy.Sky
        ),
        Tone.Lavender to CardTone(
            gradient = listOf(Color(0xFF3B2A5C), Color(0xFF2D1B4E)),
            ink = Color(0xFFE9D5FF),
            accent = Candy.Grape
        ),
        Tone.Sage to CardTone(
            gradient = listOf(Color(0xFF1A3D2E), Color(0xFF0F2D1F)),
            ink = Color(0xFFD1FAE5),
            accent = Candy.Mint
        ),
        Tone.Rose to CardTone(
            gradient = listOf(Color(0xFF4C1D2E), Color(0xFF3D1525)),
            ink = Color(0xFFFFE4E6),
            accent = Candy.Bubblegum
        ),
        Tone.Peach to CardTone(
            gradient = listOf(Color(0xFF4C351A), Color(0xFF3D2A12)),
            ink = Color(0xFFFFEDD5),
            accent = Candy.Tangerine
        ),
        Tone.Sky to CardTone(
            gradient = listOf(Color(0xFF1E3A5F), Color(0xFF142D4A)),
            ink = Color(0xFFDBEAFE),
            accent = Candy.Sky
        ),
        Tone.Slate to CardTone(
            gradient = listOf(Color(0xFF2D3A4A), Color(0xFF1E2D3D)),
            ink = Color(0xFFE2E8F0),
            accent = Candy.Tomato
        )
    )

    fun get(tone: Tone, isDark: Boolean): CardTone = if (isDark) tonesDark[tone]!! else tones[tone]!!
}

@Immutable
data class ClearColors(
    val ink: Color,
    val inkSoft: Color,
    val inkFaint: Color,
    val background: Color,
    val surface: Color,
    val separator: Color
)

val LightClearColors = ClearColors(
    ink = ClearColor.Ink,
    inkSoft = ClearColor.InkSoft,
    inkFaint = ClearColor.InkFaint,
    background = ClearColor.Background,
    surface = ClearColor.Surface,
    separator = ClearColor.Separator
)

val DarkClearColors = ClearColors(
    ink = ClearColor.InkDark,
    inkSoft = ClearColor.InkSoftDark,
    inkFaint = ClearColor.InkFaintDark,
    background = ClearColor.BackgroundDark,
    surface = ClearColor.SurfaceDark,
    separator = ClearColor.SeparatorDark
)

@Immutable
data class ClearTheme(
    val colors: ClearColors,
    val isDark: Boolean
) {
    fun cardTone(tone: Tone) = CardTones.get(tone, isDark)
}

val LocalClearTheme = staticCompositionLocalOf {
    ClearTheme(LightClearColors, false)
}

@Composable
fun ClearTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkClearColors else LightClearColors
    CompositionLocalProvider(LocalClearTheme provides ClearTheme(colors, darkTheme)) {
        MaterialTheme(
            colorScheme = if (darkTheme) darkColorScheme else lightColorScheme,
            typography = ClearTypography,
            content = content
        )
    }
}

val lightColorScheme = lightColorScheme(
    primary = Candy.Sky,
    secondary = Candy.Mint,
    tertiary = Candy.Grape,
    error = Candy.Tomato,
    surface = ClearColor.Surface,
    onSurface = ClearColor.Ink,
    outline = ClearColor.Separator
)

val darkColorScheme = darkColorScheme(
    primary = Candy.Sky,
    secondary = Candy.Mint,
    tertiary = Candy.Grape,
    error = Candy.Tomato,
    surface = ClearColor.SurfaceDark,
    onSurface = ClearColor.InkDark,
    outline = ClearColor.SeparatorDark
)

@Composable
fun clearTheme() = LocalClearTheme.current