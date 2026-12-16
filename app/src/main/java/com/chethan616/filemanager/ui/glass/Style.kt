package com.chethan616.filemanager.ui.glass

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Stable
data class GlassStyle(
    val frost: Float = 0.5f,
    val lensDepth: Float = 0.5f,
    val lensStrength: Float = 0.5f,
    val tint: Color = Color.Transparent,
    val color: Color = Color(0xFFFFFFFF),
    val brightness: Float = 1.0f,
    val rimLight: Float = 0.2f,
    val depth: Float = 1.0f,
    val prismEdge: Float = 0.0f,
    val adaptiveLuminance: Boolean = true,
    val cornerRadius: Float = 24.dp.toPx()
) {
    companion object {
        val Default = GlassStyle()
        val Frosted = GlassStyle(frost = 0.8f, lensDepth = 0.3f, rimLight = 0.1f)
        val Crystal = GlassStyle(frost = 0.2f, lensDepth = 0.8f, lensStrength = 0.8f, prismEdge = 0.3f)
        val Lite = GlassStyle(frost = 0.3f, lensDepth = 0.2f, lensStrength = 0.2f, rimLight = 0.05f)
        val MenuFrost = GlassStyle(frost = 0.7f, lensDepth = 0.4f, cornerRadius = 16.dp.toPx())
        val MenuFrostDark = GlassStyle(frost = 0.85f, lensDepth = 0.5f, tint = Color(0x80000000), cornerRadius = 16.dp.toPx())
    }
}

@Stable
interface GlassSettings {
    val style: GlassStyle
    val motionEnabled: Boolean
    val hapticsEnabled: Boolean
    val reducedMotion: Boolean
}

object GlassSettings {
    private var _instance: GlassSettings = DefaultGlassSettings
    val instance: GlassSettings
        get() = _instance
        set(value) { _instance = value }

    fun update(block: GlassStyle.() -> GlassStyle) {
        _instance = DefaultGlassSettings.copy(style = _instance.style.copy().apply(block))
    }
}

object DefaultGlassSettings : GlassSettings {
    override val style = GlassStyle.Default
    override val motionEnabled = true
    override val hapticsEnabled = true
    override val reducedMotion = false
}