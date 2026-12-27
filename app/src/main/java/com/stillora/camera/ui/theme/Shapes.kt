package com.stillora.camera.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object StilloraShapes {
    val Shapes = Shapes(
        extraSmall = RoundedCornerShape(4.dp),
        small = RoundedCornerShape(8.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(16.dp),
        extraLarge = RoundedCornerShape(24.dp),
    )

    // Custom Stillora shapes
    object Custom {
        // Button shapes
        val Button = RoundedCornerShape(10.dp)
        val ButtonSmall = RoundedCornerShape(8.dp)
        val ButtonLarge = RoundedCornerShape(12.dp)

        // Card shapes
        val Card = RoundedCornerShape(16.dp)
        val CardSmall = RoundedCornerShape(12.dp)
        val CardLarge = RoundedCornerShape(20.dp)

        // Bottom sheet
        val BottomSheet = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)

        // Dialog
        val Dialog = RoundedCornerShape(20.dp)

        // Chips and toggles
        val Chip = RoundedCornerShape(20.dp)
        val Toggle = RoundedCornerShape(16.dp)

        // Camera UI
        val ShutterButton = RoundedCornerShape(50.dp)
        val ShutterButtonInner = RoundedCornerShape(44.dp)
        val ModeSelector = RoundedCornerShape(12.dp)
        val ControlButton = RoundedCornerShape(12.dp)

        // Image/photo
        val PhotoThumbnail = RoundedCornerShape(8.dp)
        val PhotoPreview = RoundedCornerShape(4.dp)

        // Slider
        val SliderThumb = RoundedCornerShape(50.dp)
        val SliderTrack = RoundedCornerShape(4.dp)
    }
}