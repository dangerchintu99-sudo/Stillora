package com.stillora.camera.domain.model

/**
 * Immutable UI state for the Pro Camera screen.
 */
data class CameraState(
    val isCameraInitialized: Boolean = false,
    val isCameraOpen: Boolean = false,
    val isCapturing: Boolean = false,
    val cameraId: String? = null,
    val cameraFacing: Int = CameraCharacteristics.LENS_FACING_BACK,
    val flashMode: Int = ImageCapture.FLASH_MODE_OFF,
    val zoomRatio: Float = 1f,
    val minZoomRatio: Float = 1f,
    val maxZoomRatio: Float = 1f,
    val isFlashAvailable: Boolean = false,
    val error: String? = null,
    val lastCapturedUri: String? = null
)
