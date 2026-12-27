package com.stillora.camera.ui.components

import androidx.compose.animation.animateFloatAsState
import androidx.compose.animation.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stillora.camera.ui.theme.StilloraColors
import com.stillora.camera.ui.theme.StilloraShapes
import com.stillora.camera.ui.theme.StilloraTypography

@Composable
fun FramedBottomSheet(
    isOpen: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
    peekHeight: androidx.compose.ui.unit.Dp = 120.dp,
    fullHeight: androidx.compose.ui.unit.Dp = 500.dp,
    colors: BottomSheetColors = BottomSheetColors()
) {
    val (dragOffset, setDragOffset) = remember { mutableStateOf(0f) }
    val (isDragging, setIsDragging) = remember { mutableStateOf(false) }

    val targetOffset = if (isOpen) 0f else fullHeight.toPx()
    val animatedOffset = animateFloatAsState(
        targetValue = targetOffset + dragOffset,
        animationSpec = spring(dampingRatio = 0.9f, stiffness = 200f),
        label = "bottom_sheet_offset"
    )

    val sheetHeight = fullHeight.toPx()

    Box(modifier = modifier.fillMaxSize()) {
        // Backdrop
        if (isOpen || isDragging) {
            val backdropAlpha = animateFloatAsState(
                targetValue = if (isOpen) 0.5f else 0f,
                animationSpec = spring(dampingRatio = 1f, stiffness = 200f),
                label = "backdrop_alpha"
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = backdropAlpha.value))
                    .pointerInput(Unit) {
                        if (isOpen) {
                            awaitFirstDown()
                            onDismiss()
                        }
                    }
            )
        }

        // Sheet content
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(sheetHeight)
                .offset(y = animatedOffset.value.dp)
                .background(colors.background, StilloraShapes.Custom.BottomSheet)
                .clip(StilloraShapes.Custom.BottomSheet)
                .pointerInput(Unit) {
                    drag(
                        onDragStart = { setIsDragging(true) },
                        onDragEnd = {
                            setIsDragging(false)
                            setDragOffset(0f)
                            if (dragOffset > sheetHeight * 0.3) {
                                onDismiss()
                            }
                        },
                        onDrag = { change ->
                            val newOffset = (dragOffset + change.positionChange().y).coerceAtLeast(0f)
                            setDragOffset(newOffset)
                            change.consume()
                        }
                    )
                }
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Drag handle
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(peekHeight)
                        .padding(top = 12.dp)
                        .align(Alignment.CenterHorizontally)
                ) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .align(Alignment.Center)
                            .background(colors.handle, RoundedCornerShape(2.dp))
                    )
                }

                // Content
                content()
            }
        }
    }
}

data class BottomSheetColors(
    val background: Color = StilloraColors.Surface,
    val handle: Color = StilloraColors.Border
)

@Composable
fun FramedTopBar(
    modifier: Modifier = Modifier,
    title: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcons: List<@Composable () -> Unit> = emptyList(),
    onLeadingClick: (() -> Unit)? = null,
    colors: TopBarColors = TopBarColors()
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 16.dp)
            .background(colors.background)
            .align(Alignment.CenterVertically)
    ) {
        leadingIcon?.let { icon ->
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .pointerInput(Unit) {
                        onLeadingClick?.let { click ->
                            awaitFirstDown()
                            click()
                        }
                    }
            ) {
                icon()
            }
        }

        title?.let { titleText ->
            Text(
                text = titleText,
                style = StilloraTypography.Typography.titleLarge,
                color = colors.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }

        Row(
            modifier = Modifier
                .wrapContentSize()
                .align(Alignment.CenterVertically)
        ) {
            trailingIcons.forEach { icon ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .padding(start = 8.dp)
                ) {
                    icon()
                }
            }
        }
    }
}

data class TopBarColors(
    val background: Color = StilloraColors.Surface,
    val title: Color = StilloraColors.OnSurface,
    val icon: Color = StilloraColors.OnSurface
)

@Composable
fun FramedNavigationBar(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    items: List<NavigationItem>,
    colors: NavigationBarColors = NavigationBarColors()
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .padding(bottom = 16.dp, horizontal = 24.dp)
            .background(colors.background)
            .align(Alignment.CenterVertically)
    ) {
        items.forEachIndexed { index, item ->
            val isSelected = index == selectedIndex
            val iconColor = animateColorAsState(
                targetValue = if (isSelected) colors.selectedIcon else colors.icon,
                label = "nav_icon_$index"
            )
            val labelColor = animateColorAsState(
                targetValue = if (isSelected) colors.selectedLabel else colors.label,
                label = "nav_label_$index"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth(1f)
                    .height(56.dp)
                    .pointerInput(Unit) {
                        awaitFirstDown()
                        onItemSelected(index)
                    }
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = androidx.compose.foundation.arrangement.Arrangement.Center
                ) {
                    item.icon()
                    if (item.showLabel) {
                        Text(
                            text = item.label,
                            style = StilloraTypography.Typography.labelSmall,
                            color = labelColor.value,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

data class NavigationItem(
    val icon: @Composable () -> Unit,
    val label: String,
    val showLabel: Boolean = true
)

data class NavigationBarColors(
    val background: Color = StilloraColors.Surface,
    val icon: Color = StilloraColors.OnSurfaceVariant,
    val selectedIcon: Color = StilloraColors.Accent,
    val label: Color = StilloraColors.OnSurfaceMuted,
    val selectedLabel: Color = StilloraColors.Accent
)