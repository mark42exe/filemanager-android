package com.kyant.backdrop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.DrawScope

data class BackdropState(
    val frost: Float = 0.5f,
    val lensDepth: Float = 0.5f,
    val lensStrength: Float = 0.5f,
    val tint: Long = 0x00000000,
    val color: Long = 0xFFFFFFFF,
    val brightness: Float = 1.0f,
    val rimLight: Float = 0.2f,
    val depth: Float = 1.0f,
    val prismEdge: Float = 0.0f
)

@Composable
fun rememberLayerBackdrop(): BackdropState {
    return BackdropState()
}

val LocalBackdrop: ProvidableCompositionLocal<BackdropState?> = staticCompositionLocalOf { null }

@Composable
fun Modifier.layerBackdrop(backdrop: BackdropState): Modifier = this

fun DrawScope.drawBackdrop(backdrop: BackdropState, size: androidx.compose.ui.geometry.Size) {
    // Placeholder for actual backdrop drawing
}