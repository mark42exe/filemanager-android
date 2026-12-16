package com.chethan616.filemanager.ui.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifier
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawRect
import androidx.compose.ui.graphics.drawscope.drawRoundRect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chethan616.filemanager.ui.theme.Candy
import com.chethan616.filemanager.ui.theme.ClearType
import com.chethan616.filemanager.ui.theme.clearTheme
import com.chethan616.filemanager.ui.theme.rememberGlassInk
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.Alignment.CenterVertically
import androidx.compose.ui.Modifier.align
import androidx.compose.foundation.layout.heightIn

@Composable
fun GlassCircle(
    modifier: Modifier = Modifier,
    tint: Color = Color.Transparent,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance
    val pressed = remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .size(44.dp)
            .clip(RoundedCornerShape(50))
            .background(
                Color.White.copy(alpha = if (settings.style.frost > 0.5) 0.2f else 0.1f),
                RoundedCornerShape(50)
            )
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { pressed.value = true },
                    onRelease = { pressed.value = false },
                    onTap = { onClick() }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
fun GlassPill(
    modifier: Modifier = Modifier,
    tint: Color = Color.Transparent,
    enabled: Boolean = true,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance
    val pressed = remember { mutableStateOf(false) }

    val backgroundColor = if (tint != Color.Transparent) {
        tint.copy(alpha = 0.9f)
    } else {
        Color.White.copy(alpha = if (settings.style.frost > 0.5) 0.25f else 0.15f)
    }

    val contentColor = if (tint != Color.Transparent) {
        if (tint == Candy.Lemon) Color.Black else Color.White
    } else {
        ink
    }

    Box(
        modifier = modifier
            .height(44.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(backgroundColor, RoundedCornerShape(50))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { if (enabled) pressed.value = true },
                    onRelease = { pressed.value = false },
                    onTap = { if (enabled) onClick() }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides contentColor) {
            content()
        }
    }
}

@Composable
fun GlassChip(
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    tint: Color = Color.Transparent,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    val backgroundColor = if (selected) {
        (if (tint != Color.Transparent) tint else Candy.Sky).copy(alpha = 0.9f)
    } else {
        Color.White.copy(alpha = if (settings.style.frost > 0.5) 0.2f else 0.1f)
    }

    val contentColor = if (selected) {
        if ((tint != Color.Transparent ? tint : Candy.Sky) == Candy.Lemon) Color.Black else Color.White
    } else {
        ink
    }

    Box(
        modifier = modifier
            .height(32.dp)
            .padding(horizontal = 12.dp)
            .clip(RoundedCornerShape(50))
            .background(backgroundColor, RoundedCornerShape(50))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides contentColor) {
            content()
        }
    }
}

@Composable
fun Modifier.glassBar(
    modifier: Modifier = Modifier,
    style: GlassStyle = GlassSettings.instance.style
): Modifier = modifier
    .fillMaxWidth()
    .height(56.dp)
    .background(
        Color.White.copy(alpha = style.frost * 0.3f),
        RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    )
    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    style: GlassStyle = GlassSettings.instance.style,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    Box(
        modifier = modifier
            .background(
                Color.White.copy(alpha = settings.style.frost * 0.3f),
                RoundedCornerShape(24.dp)
            )
            .clip(RoundedCornerShape(24.dp)),
        contentAlignment = Alignment.TopStart
    ) {
        CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides ink) {
            content()
        }
    }
}

fun Modifier.washPanel(style: GlassStyle = GlassSettings.instance.style): Modifier = this
    .background(Color.White.copy(alpha = style.frost * 0.25f), RoundedCornerShape(20.dp))
    .clip(RoundedCornerShape(20.dp))

@Composable
fun GlassMenu(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.3f))
            .clickable(onClick = onDismiss),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(280.dp)
                .washPanel(settings.style.copy(cornerRadius = 16.dp.toPx()))
                .padding(16.dp),
            contentAlignment = Alignment.TopStart
        ) {
            CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides ink) {
                content()
            }
        }
    }
}

@Composable
fun MenuCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .washPanel()
            .padding(12.dp),
        contentAlignment = Alignment.TopStart
    ) {
        CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides ink) {
            content()
        }
    }
}

@Composable
fun GlassDialog(
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    androidx.compose.material3.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.material3.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .width(320.dp)
                .washPanel(settings.style.copy(cornerRadius = 28.dp.toPx()))
                .padding(24.dp),
            contentAlignment = Alignment.TopStart
        ) {
            CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides ink) {
                content()
            }
        }
    }
}

@Composable
fun GlassSheet(
    sheetState: androidx.compose.material3.ModalBottomSheetState,
    content: @Composable () -> Unit
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    androidx.compose.material3.ModalBottomSheetLayout(
        sheetState = sheetState,
        sheetContent = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .washPanel(settings.style.copy(cornerRadius = 28.dp.toPx()))
                    .padding(24.dp)
                    .heightIn(min = 200.dp, max = 600.dp),
                contentAlignment = Alignment.TopStart
            ) {
                CompositionLocalProvider(androidx.compose.ui.text.LocalTextColor provides ink) {
                    content()
                }
            }
        },
        sheetShape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) { content() }
    }
}

@Composable
fun GlassTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    label: String? = null,
    placeholder: String = "",
    keyboardOptions: androidx.compose.ui.text.input.KeyboardOptions = androidx.compose.ui.text.input.KeyboardOptions.Default,
    keyboardActions: androidx.compose.ui.text.input.KeyboardActions = androidx.compose.ui.text.input.KeyboardActions.Default,
    singleLine: Boolean = true,
    visualTransformation: androidx.compose.ui.text.input.VisualTransformation = androidx.compose.ui.text.input.VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    androidx.compose.material3.TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .washPanel(settings.style.copy(cornerRadius = 16.dp.toPx())),
        label = { if (label != null) Text(label, style = ClearType.Label) },
        placeholder = { Text(placeholder, style = ClearType.Body.copy(color = ink.copy(alpha = 0.5f))) },
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon,
        colors = androidx.compose.material3.TextFieldDefaults.textFieldColors(
            containerColor = Color.Transparent,
            focusedIndicatorColor = Candy.Sky,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            textColor = ink,
            placeholderColor = ink.copy(alpha = 0.5f),
            labelColor = ink.copy(alpha = 0.7f),
            cursorColor = Candy.Sky
        )
    )
}

@Composable
fun GlassToast(
    message: String,
    duration: Int = 2000
) {
    // Simplified toast implementation
    // In a real app, use Snackbar or a custom toast system
}

@Composable
fun GlassBackButton(
    onClick: () -> Unit,
    tint: Color = Color.Transparent
) {
    GlassCircle(tint = tint, onClick = onClick) {
        androidx.compose.material.icons.Icons.Filled.ArrowBack(
            modifier = Modifier.size(24.dp),
            tint = if (tint != Color.Transparent) Color.White else rememberGlassInk()
        )
    }
}

fun Modifier.pressable(
    onClick: () -> Unit,
    pressedScale: Float = 0.9f,
    enabled: Boolean = true
): Modifier = this
    .pointerInput(Unit) {
        detectTapGestures(
            onPress = { /* scale animation would go here */ },
            onRelease = { /* scale back */ },
            onTap = { if (enabled) onClick() }
        )
    }
    .graphicsLayer {
        // Scale animation would be driven by state
    }

@Composable
fun OutlinedFileCard(
    modifier: Modifier = Modifier,
    name: String,
    size: String,
    date: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null
) {
    val ink = rememberGlassInk()
    val settings = GlassSettings.instance

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(Color.White.copy(alpha = settings.style.frost * 0.15f), RoundedCornerShape(16.dp))
            .border(1.dp, settings.style.color.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .padding(16.dp)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { onClick() },
                    onLongPress = { onLongClick?.invoke() }
                )
            },
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = CenterVertically
        ) {
            Box(modifier = Modifier.size(40.dp), contentAlignment = Alignment.Center) {
                icon()
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = ClearType.BodyStrong, maxLines = 1, overflow = androidx.compose.ui.text.TextOverflow.Ellipsis)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(size, style = ClearType.Caption.copy(color = ink.copy(alpha = 0.7f)))
                    Text("·", style = ClearType.Caption.copy(color = ink.copy(alpha = 0.5f)))
                    Text(date, style = ClearType.Caption.copy(color = ink.copy(alpha = 0.7f)))
                }
            }
            androidx.compose.material.icons.Icons.Filled.ChevronRight(
                modifier = Modifier.size(20.dp),
                tint = ink.copy(alpha = 0.5f)
            )
        }
    }
}