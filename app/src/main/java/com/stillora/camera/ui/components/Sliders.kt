package com.stillora.camera.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.Dp
import com.stillora.camera.ui.theme.StilloraColors
import com.stillora.camera.ui.theme.StilloraShapes
import com.stillora.camera.ui.theme.StilloraTypography

@Composable
fun FramedSlider(
    modifier: Modifier = Modifier,
    value: Float,
    onValueChange: (Float) -> Unit,
    enabled: Boolean = true,
    min: Float = 0f,
    max: Float = 1f,
    steps: Int = 100,
    showValue: Boolean = true,
    valueFormatter: (Float) -> String = { "%.0f".format(it * 100) },
    colors: SliderColors = SliderColors(),
    label: String? = null
) {
    val (dragging, setDragging) = remember { mutableStateOf(false) }
    val (internalValue, setInternalValue) = remember { mutableStateOf(value) }

    // Sync with external value
    if (value != internalValue && !dragging) {
        setInternalValue(value)
    }

    val progress = (internalValue - min) / (max - min)
    val trackColor = animateColorAsState(
        targetValue = if (enabled) colors.activeTrack else colors.inactiveTrack,
        label = "slider_track"
    )
    val thumbColor = animateColorAsState(
        targetValue = if (enabled) colors.thumb else colors.inactiveThumb,
        label = "slider_thumb"
    )
    val labelColor = animateColorAsState(
        targetValue = if (enabled) colors.valueLabel else colors.inactiveValueLabel,
        label = "slider_label"
    )

    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null) {
            Text(
                text = label,
                style = StilloraTypography.Custom.CameraSetting,
                color = labelColor.value,
                modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .pointerInput(Unit) {
                    if (enabled) {
                        drag(
                            onDragStart = { setDragging(true) },
                            onDragEnd = { setDragging(false) },
                            onDrag = { change ->
                                val newProgress = (internalValue + change.positionChange().x / change.consume().width * (max - min))
                                    .coerceIn(min, max)
                                setInternalValue(newProgress)
                                onValueChange(newProgress)
                            }
                        )
                    }
                }
        ) {
            // Track background
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .align(Alignment.CenterVertically)
                    .background(colors.trackBackground, StilloraShapes.Custom.SliderTrack)
            )

            // Active track
            Box(
                modifier = Modifier
                    .width(progress)
                    .fillMaxHeight()
                    .align(Alignment.CenterVertically)
                    .background(trackColor.value, StilloraShapes.Custom.SliderTrack)
            )

            // Thumb
            val thumbX = (progress * (modifier.maxWidth?.toPx() ?: 300f) - 12.dp.toPx()).coerceIn(0f, (modifier.maxWidth?.toPx() ?: 300f) - 24.dp.toPx())

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .offset(x = thumbX.dp)
                    .align(Alignment.CenterVertically)
                    .clip(StilloraShapes.Custom.SliderThumb)
                    .background(thumbColor.value, StilloraShapes.Custom.SliderThumb)
                    .graphicsLayer {
                        scaleX = if (dragging && enabled) 1.2f else 1f
                        scaleY = if (dragging && enabled) 1.2f else 1f
                    }
            )
        }

        if (showValue) {
            Text(
                text = valueFormatter(internalValue),
                style = StilloraTypography.Custom.ExposureValue,
                color = labelColor.value,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}

data class SliderColors(
    val trackBackground: Color = StilloraColors.BorderSubtle,
    val activeTrack: Color = StilloraColors.Accent,
    val inactiveTrack: Color = StilloraColors.Border,
    val thumb: Color = StilloraColors.Accent,
    val inactiveThumb: Color = StilloraColors.OnSurfaceMuted,
    val valueLabel: Color = StilloraColors.OnSurface,
    val inactiveValueLabel: Color = StilloraColors.OnSurfaceMuted
)

@Composable
fun FramedVerticalSlider(
    modifier: Modifier = Modifier,
    value: Float,
    onValueChange: (Float) -> Unit,
    enabled: Boolean = true,
    min: Float = 0f,
    max: Float = 1f,
    showValue: Boolean = true,
    valueFormatter: (Float) -> String = { "%.0f".format(it * 100) },
    colors: SliderColors = SliderColors(),
    label: String? = null
) {
    val (dragging, setDragging) = remember { mutableStateOf(false) }
    val (internalValue, setInternalValue) = remember { mutableStateOf(value) }

    if (value != internalValue && !dragging) {
        setInternalValue(value)
    }

    val progress = (internalValue - min) / (max - min)
    val trackColor = animateColorAsState(
        targetValue = if (enabled) colors.activeTrack else colors.inactiveTrack,
        label = "vslider_track"
    )
    val thumbColor = animateColorAsState(
        targetValue = if (enabled) colors.thumb else colors.inactiveThumb,
        label = "vslider_thumb"
    )

    Row(modifier = modifier.height(200.dp).fillMaxWidth()) {
        if (label != null) {
            Text(
                text = label,
                style = StilloraTypography.Custom.CameraSetting,
                color = StilloraColors.OnSurfaceVariant,
                modifier = Modifier
                    .width(50.dp)
                    .padding(top = 40.dp)
                    .align(Alignment.CenterVertically)
            )
        }

        Box(
            modifier = Modifier
                .width(48.dp)
                .fillMaxHeight()
                .pointerInput(Unit) {
                    if (enabled) {
                        drag(
                            onDragStart = { setDragging(true) },
                            onDragEnd = { setDragging(false) },
                            onDrag = { change ->
                                val newProgress = (internalValue - change.positionChange().y / change.consume().height * (max - min))
                                    .coerceIn(min, max)
                                setInternalValue(newProgress)
                                onValueChange(newProgress)
                            }
                        )
                    }
                }
        ) {
            // Track background
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .align(Alignment.CenterHorizontally)
                    .background(colors.trackBackground, StilloraShapes.Custom.SliderTrack)
            )

            // Active track (from bottom)
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(progress)
                    .align(Alignment.Bottom)
                    .background(trackColor.value, StilloraShapes.Custom.SliderTrack)
            )

            // Thumb
            val thumbY = ((1 - progress) * (200.dp.toPx() - 24.dp.toPx())).coerceIn(0f, 200.dp.toPx() - 24.dp.toPx())

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .offset(y = thumbY.dp)
                    .align(Alignment.CenterHorizontally)
                    .clip(StilloraShapes.Custom.SliderThumb)
                    .background(thumbColor.value, StilloraShapes.Custom.SliderThumb)
                    .graphicsLayer {
                        scaleX = if (dragging && enabled) 1.2f else 1f
                        scaleY = if (dragging && enabled) 1.2f else 1f
                    }
            )
        }

        if (showValue) {
            Text(
                text = valueFormatter(internalValue),
                style = StilloraTypography.Custom.ExposureValue,
                color = StilloraColors.OnSurface,
                modifier = Modifier
                    .width(60.dp)
                    .padding(top = 40.dp)
                    .align(Alignment.CenterVertically)
            )
        }
    }
}