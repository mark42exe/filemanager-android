package com.chethan616.filemanager.ui.glass

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.Tween
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.dp

object GlassMotion {
    private val settings = GlassSettings.instance

    private fun adjusted(spec: AnimationSpec<Float>): AnimationSpec<Float> {
        if (!settings.motionEnabled || settings.reducedMotion) {
            return Tween(0)
        }
        return spec
    }

    val unfold: AnimationSpec<Float> = adjusted(
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
    )

    val fold: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 150, easing = androidx.compose.animation.core.Easing.OutCubic)
    )

    val morph: AnimationSpec<Float> = adjusted(
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
    )

    val morphOpen: AnimationSpec<Float> = adjusted(
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
    )

    val morphClose: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 200, easing = androidx.compose.animation.core.Easing.OutCubic)
    )

    val pop: AnimationSpec<Float> = adjusted(
        spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)
    )

    val shape: AnimationSpec<Float> = adjusted(
        spring(dampingRatio = Spring.DampingRatioMedium, stiffness = Spring.StiffnessMedium)
    )

    val shapeBack: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 100, easing = androidx.compose.animation.core.Easing.OutCubic)
    )
}

object Fluid {
    private val settings = GlassSettings.instance

    private fun adjusted(spec: AnimationSpec<Float>): AnimationSpec<Float> {
        if (!settings.motionEnabled || settings.reducedMotion) {
            return Tween(0)
        }
        return spec
    }

    val quick: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 150, easing = androidx.compose.animation.core.Easing.OutCubic)
    )

    val fade: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 200, easing = androidx.compose.animation.core.Easing.Linear)
    )

    val dismiss: AnimationSpec<Float> = adjusted(
        tween(durationMillis = 150, easing = androidx.compose.animation.core.Easing.InCubic)
    )
}

object FluidEase {
    val Ease = androidx.compose.animation.core.Easing.OutCubic
}