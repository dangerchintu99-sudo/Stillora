package com.stillora.camera.domain.repository

import com.stillora.camera.domain.model.CameraCaptureResult
import com.stillora.camera.domain.model.CameraState
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for camera operations.
 * Abstracts CameraX details from the UI layer.
 */
interface CameraRepository {

    /**
     * Emits the current camera state.
     */
    fun observeCameraState(): Flow<CameraState>

    /**
     * Emits photo capture results.
     */
    fun observeCaptureResult(): Flow<CameraCaptureResult>

    /**
     * Requests camera permissions. Returns true if granted.
     */
    suspend fun requestCameraPermissions(): Boolean

    /**
     * Checks whether camera permission is currently granted.
     */
    fun hasCameraPermission(): Boolean

    /**
     * Switches between front and back camera.
     */
    suspend fun switchCamera()

    /**
     * Sets the flash mode.
     */
    suspend fun setFlashMode(flashMode: Int)

    /**
     * Sets the zoom ratio (clamped to supported range).
     */
    suspend fun setZoomRatio(zoomRatio: Float)

    /**
     * Performs tap-to-focus at the given normalized coordinates (0-1).
     */
    suspend fun focusAtTap(x: Float, y: Float)

    /**
     * Captures a photo and saves it to MediaStore.
     */
    suspend fun capturePhoto(): CameraCaptureResult

    /**
     * Releases camera resources.
     */
    suspend fun closeCamera()
}
