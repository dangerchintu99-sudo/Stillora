package com.stillora.camera.ui.viewmodel

import android.app.Application
import android.content.Intent
import android.provider.Settings
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.stillora.camera.domain.model.CameraCaptureResult
import com.stillora.camera.domain.model.CameraState
import com.stillora.camera.domain.repository.CameraRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel for the Pro Camera screen.
 *
 * Owns the CameraX lifecycle binding, permission request, and all camera
 * user actions (capture, switch, flash, zoom, focus).
 */
class ProCameraViewModel(
    application: Application,
    private val cameraRepository: CameraRepository
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(CameraState())
    val uiState: kotlinx.coroutines.flow.StateFlow<CameraState> = _uiState.asStateFlow()

    private val _captureResult = MutableStateFlow<CameraCaptureResult>(CameraCaptureResult.InProgress)
    val captureResult: kotlinx.coroutines.flow.StateFlow<CameraCaptureResult> =
        _captureResult.asStateFlow()

    init {
        // Mirror repository state into the UI state
        viewModelScope.launch {
            cameraRepository.observeCameraState().collect { state ->
                _uiState.value = state
            }
        }
        viewModelScope.launch {
            cameraRepository.observeCaptureResult().collect { result ->
                _captureResult.value = result
            }
        }
    }

    /** Whether the camera permission is currently granted. */
    fun hasCameraPermission(): Boolean = cameraRepository.hasCameraPermission()

    /**
     * Launches the system camera permission request. The Activity must register
     * an [ActivityResultContracts.RequestMultiplePermissions] launcher and call
     * [onPermissionResult] with the result.
     */
    fun requestCameraPermissionLauncher(): ActivityResultContracts.RequestMultiplePermissions {
        return ActivityResultContracts.RequestMultiplePermissions(
            arrayOf(
                android.Manifest.permission.CAMERA
            )
        )
    }

    /** Call this from the Activity with the permission request result. */
    fun onPermissionResult(isGranted: Boolean) {
        if (isGranted) {
            viewModelScope.launch {
                initializeCamera()
            }
        }
    }

    /** Bind the camera to a LifecycleOwner (must be called from a Compose effect with a valid owner). */
    fun bindCamera(lifecycleOwner: androidx.lifecycle.LifecycleOwner, cameraFacing: Int) =
        viewModelScope.launch {
            cameraRepository.bindCamera(lifecycleOwner, cameraFacing)
        }

    /** Switch between front and back camera. */
    fun switchCamera() = viewModelScope.launch {
        cameraRepository.switchCamera()
    }

    /** Toggle flash on/off. */
    fun toggleFlash() = viewModelScope.launch {
        val next = if (uiState.value.flashMode == androidx.camera.core.ImageCapture.FLASH_MODE_OFF) {
            androidx.camera.core.ImageCapture.FLASH_MODE_ON
        } else {
            androidx.camera.core.ImageCapture.FLASH_MODE_OFF
        }
        cameraRepository.setFlashMode(next)
    }

    /** Set zoom ratio (0-1 normalized input from UI slider/gesture). */
    fun setZoomRatio(zoomRatio: Float) = viewModelScope.launch {
        cameraRepository.setZoomRatio(zoomRatio)
    }

    /** Tap-to-focus at normalized coordinates (0-1). */
    fun focusAtTap(x: Float, y: Float) = viewModelScope.launch {
        cameraRepository.focusAtTap(x, y)
    }

    /** Capture a photo. Returns the result flow via [captureResult]. */
    fun capturePhoto() = viewModelScope.launch {
        cameraRepository.capturePhoto()
    }

    /** Close the camera and release resources. */
    fun closeCamera() = viewModelScope.launch {
        cameraRepository.closeCamera()
    }

    /** Opens app settings so the user can grant camera permission manually. */
    fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
        val uri = android.net.Uri.fromParts("package", application.packageName, null)
        intent.data = uri
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        application.startActivity(intent)
    }

    companion object {
        val CAMERA_PERMISSION = android.Manifest.permission.CAMERA
    }
}
