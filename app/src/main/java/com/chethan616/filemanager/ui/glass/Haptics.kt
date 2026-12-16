package com.chethan616.filemanager.ui.glass

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.HapticFeedbackConstants
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import kotlin.math.min

enum class Feel {
    Tap,
    Tick,
    ToggleOn,
    ToggleOff,
    Rise,
    Fall,
    Press,
    Confirm,
    Reject,
    Spin
}

@Composable
fun rememberFeel(): (Feel) -> Unit {
    val context = LocalContext.current
    val settings = GlassSettings.instance

    return remember(context, settings.hapticsEnabled) { feel ->
        if (!settings.hapticsEnabled) return@remember

        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (!vibrator.hasVibrator()) return@remember

        when (feel) {
            Feel.Tap -> vibrator.vibrate(VibrationEffect.createOneShot(8, VibrationEffect.DEFAULT_AMPLITUDE))
            Feel.Tick -> vibrator.vibrate(VibrationEffect.createOneShot(4, VibrationEffect.DEFAULT_AMPLITUDE))
            Feel.ToggleOn -> vibrator.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 10, 5, 15), -1))
            Feel.ToggleOff -> vibrator.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 15, 5, 10), -1))
            Feel.Rise -> vibrator.vibrate(VibrationEffect.createOneShot(12, VibrationEffect.DEFAULT_AMPLITUDE))
            Feel.Fall -> vibrator.vibrate(VibrationEffect.createOneShot(10, VibrationEffect.DEFAULT_AMPLITUDE))
            Feel.Press -> vibrator.vibrate(VibrationEffect.createOneShot(30, VibrationEffect.DEFAULT_AMPLITUDE))
            Feel.Confirm -> vibrator.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 10, 5, 10, 5, 20), -1))
            Feel.Reject -> vibrator.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 30, 10, 30), -1))
            Feel.Spin -> vibrator.vibrate(VibrationEffect.createOneShot(6, VibrationEffect.DEFAULT_AMPLITUDE))
        }
    }
}

@Composable
fun FeltSlider(
    modifier: Modifier = Modifier,
    value: Float,
    onValueChange: (Float) -> Unit,
    range: androidx.compose.ui.unit.ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 10,
    tint: Color = Candy.Sky
) {
    val feel = rememberFeel()
    var lastStep by remember { mutableStateOf(-1) }

    val stepSize = (range.endInclusive - range.start) / steps
    val currentStep = ((value - range.start) / stepSize).roundToInt()

    if (currentStep != lastStep && currentStep in 0..steps) {
        feel(Feel.Tick)
        lastStep = currentStep
    }

    androidx.compose.material3.Slider(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        valueRange = range,
        steps = steps,
        colors = androidx.compose.material3.SliderDefaults.colors(
            thumbColor = tint,
            trackColor = tint.copy(alpha = 0.3f),
            activeTrackColor = tint,
            inactiveTrackColor = tint.copy(alpha = 0.1f)
        )
    )
}