package com.stillora.camera.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.awaitFirstDown
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.Dp
import com.stillora.camera.ui.theme.StilloraColors
import com.stillora.camera.ui.theme.StilloraShapes
import com.stillora.camera.ui.theme.StilloraTheme
import com.stillora.camera.ui.theme.StilloraTypography
import com.stillora.camera.ui.theme.StilloraTypography.Custom
import com.stillora.camera.ui.theme.StilloraTypography.Typography
import com.stillora.camera.ui.theme.StilloraColors

@Composable
fun FramedButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonColors(),
    content: @Composable () -> Unit
) {
    val pressed = remember { mutableStateOf(false) }
    val bgColor = animateColorAsState(
        targetValue = if (!enabled) colors.disabledBackground
        else if (pressed.value) colors.pressedBackground
        else colors.background,
        label = "button_bg"
    )
    val contentColor = animateColorAsState(
        targetValue = if (!enabled) colors.disabledContent
        else colors.content,
        label = "button_content"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(StilloraShapes.Custom.Button)
            .background(bgColor.value, StilloraShapes.Custom.Button)
            .pointerInput(Unit) {
                if (enabled) {
                    while (true) {
                        awaitFirstDown()
                        pressed.value = true
                        try {
                            onClick()
                        } finally {
                            pressed.value = false
                        }
                    }
                }
            }
    ) {
        content()
    }
}

data class ButtonColors(
    val background: Color = StilloraColors.Accent,
    val pressedBackground: Color = StilloraColors.AccentVariant,
    val disabledBackground: Color = StilloraColors.Border,
    val content: Color = StilloraColors.AccentOnSurface,
    val disabledContent: Color = StilloraColors.OnSurfaceMuted
)

@Composable
fun FramedIconButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    size: Dp = 48.dp,
    colors: IconButtonColors = IconButtonColors(),
    content: @Composable () -> Unit
) {
    val pressed = remember { mutableStateOf(false) }
    val bgColor = animateColorAsState(
        targetValue = if (!enabled) colors.disabledBackground
        else if (pressed.value) colors.pressedBackground
        else colors.background,
        label = "icon_button_bg"
    )
    val scale = animateFloatAsState(
        targetValue = if (pressed.value && enabled) 0.9f else 1f,
        label = "icon_button_scale"
    )

    Box(
        modifier = modifier
            .size(size)
            .clip(StilloraShapes.Custom.ControlButton)
            .background(bgColor.value, StilloraShapes.Custom.ControlButton)
            .graphicsLayer { scaleX = scale.value; scaleY = scale.value }
            .pointerInput(Unit) {
                if (enabled) {
                    while (true) {
                        awaitFirstDown()
                        pressed.value = true
                        try {
                            onClick()
                        } finally {
                            pressed.value = false
                        }
                    }
                }
            }
    ) {
        content()
    }
}

data class IconButtonColors(
    val background: Color = StilloraColors.SurfaceVariant,
    val pressedBackground: Color = StilloraColors.SurfaceElevated,
    val disabledBackground: Color = StilloraColors.BorderSubtle,
    val content: Color = StilloraColors.OnSurface,
    val disabledContent: Color = StilloraColors.OnSurfaceMuted
)

@Composable
fun FramedShutterButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    isCapturing: Boolean = false,
    size: Dp = 72.dp
) {
    val pressed = remember { mutableStateOf(false) }
    val innerScale = animateFloatAsState(
        targetValue = if (isCapturing) 0.6f else (if (pressed.value && enabled) 0.9f else 1f),
        label = "shutter_inner_scale"
    )
    val outerScale = animateFloatAsState(
        targetValue = if (pressed.value && enabled && !isCapturing) 0.95f else 1f,
        label = "shutter_outer_scale"
    )

    Box(
        modifier = modifier
            .size(size)
            .clip(StilloraShapes.Custom.ShutterButton)
            .graphicsLayer { scaleX = outerScale.value; scaleY = outerScale.value }
            .pointerInput(Unit) {
                if (enabled && !isCapturing) {
                    while (true) {
                        awaitFirstDown()
                        pressed.value = true
                        try {
                            onClick()
                        } finally {
                            pressed.value = false
                        }
                    }
                }
            }
    ) {
        Box(
            modifier = Modifier
                .size(size - 8.dp)
                .clip(StilloraShapes.Custom.ShutterButtonInner)
                .graphicsLayer { scaleX = innerScale.value; scaleY = innerScale.value }
                .align(Alignment.Center)
                .background(
                    if (isCapturing) StilloraColors.Error
                    else StilloraColors.OnSurface,
                    StilloraShapes.Custom.ShutterButtonInner
                )
        )
    }
}

@Composable
fun FramedModeSelector(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    onModeSelected: (Int) -> Unit,
    modes: List<String>,
    colors: ModeSelectorColors = ModeSelectorColors()
) {
    Row(modifier = modifier) {
        modes.forEachIndexed { index, mode ->
            val isSelected = index == selectedIndex
            val bgColor = animateColorAsState(
                targetValue = if (isSelected) colors.selectedBackground else colors.background,
                label = "mode_selector_bg_$index"
            )
            val textColor = animateColorAsState(
                targetValue = if (isSelected) colors.selectedContent else colors.content,
                label = "mode_selector_text_$index"
            )

            FramedButton(
                modifier = Modifier
                    .fillMaxWidth(1f)
                    .padding(horizontal = 4.dp),
                onClick = { onModeSelected(index) },
                colors = ButtonColors(
                    background = bgColor.value,
                    pressedBackground = bgColor.value.copy(alpha = 0.8f),
                    disabledBackground = colors.background,
                    content = textColor.value,
                    disabledContent = colors.content
                )
            ) {
                Text(
                    text = mode.uppercase(),
                    style = Custom.CameraModeLabel,
                    color = textColor.value,
                    textAlign = androidx.compose.ui.text.TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)
                )
            }
        }
    }
}

data class ModeSelectorColors(
    val background: Color = StilloraColors.SurfaceVariant,
    val selectedBackground: Color = StilloraColors.Accent,
    val content: Color = StilloraColors.OnSurfaceVariant,
    val selectedContent: Color = StilloraColors.AccentOnSurface
)