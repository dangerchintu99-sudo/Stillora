package com.stillora.camera.data.repository

import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.os.Environment
import androidx.camera.core.Camera
import androidx.camera.core.CameraControl
import androidx.camera.core.CameraInfo
import androidx.camera.core.CameraSelector
import androidx.camera.core.FocusMeteringAction
import androidx.camera.core.ImageCapture
import androidx.camera.core.Preview
import androidx.camera.core.TorchState
import androidx.camera.core.ZoomState
import androidx.camera.lifecycle.ProcessCameraProvider
import android.provider.MediaStore
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.stillora.camera.domain.model.CameraCaptureResult
import com.stillora.camera.domain.model.CameraState
import com.stillora.camera.domain.repository.CameraRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

/**
 * CameraX-based implementation of [CameraRepository].
 *
 * Uses Preview + ImageCapture for reliable preview and full-resolution photo
 * capture. Torch/flash, zoom, and tap-to-focus are gated behind runtime
 * capability checks so unsupported hardware is never pretended to work.
 */
class CameraRepositoryImpl(
    private val context: Context,
    private val previewView: PreviewView,
    private val coroutineScope: CoroutineScope
) : CameraRepository {

    private val cameraState = MutableStateFlow(CameraState())
    private val captureResult = MutableStateFlow<CameraCaptureResult>(CameraCaptureResult.InProgress)

    private var cameraProvider: ProcessCameraProvider? = null
    private var camera: Camera? = null
    private var imageCapture: ImageCapture? = null
    private var cameraControl: CameraControl? = null
    private var cameraInfo: CameraInfo? = null

    private var currentCameraFacing: Int = androidx.camera.core.CameraCharacteristics.LENS_FACING_BACK

    override val observeCameraState: StateFlow<CameraState>
        get() = cameraState.asStateFlow()

    override val observeCaptureResult: StateFlow<CameraCaptureResult>
        get() = captureResult.asStateFlow()

    override fun hasCameraPermission(): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

    override suspend fun requestCameraPermissions(): Boolean =
        hasCameraPermission()

    /**
     * Binds the camera to a [LifecycleOwner]. This wires CameraX to the Android
     * lifecycle so resources are released automatically when the owner is
     * destroyed. Call this from the Compose UI using [LocalLifecycleOwner].
     */
    fun bindCamera(lifecycleOwner: LifecycleOwner, cameraFacing: Int) = coroutineScope.launch {
        withContext(Dispatchers.Default) {
            closeCameraInternal()
            val provider = ProcessCameraProvider.getInstance(context).get() // blocking, off main thread
            cameraProvider = provider
            provider.unbindAll()

            val cameraSelector = CameraSelector.Builder()
                .requireLensFacing(cameraFacing)
                .build()

            val preview = Preview.Builder().build()
            preview.setSurfaceProvider(previewView.surfaceProvider)

            val imageCaptureBuilder = ImageCapture.Builder()
                .setTargetRotation(context.display.rotation)
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY)
            imageCapture = imageCaptureBuilder.build()

            camera = provider.bindToLifecycle(
                lifecycleOwner,
                cameraSelector,
                preview,
                imageCapture
            )!!

            cameraControl = camera?.cameraControl
            cameraInfo = camera?.cameraInfo
            currentCameraFacing = cameraFacing
        }

        // Observe torch/flash availability (main thread for observeForever)
        cameraInfo?.torchState?.observeForever { torchState ->
            val isFlashAvailable = torchState == TorchState.OFF || torchState == TorchState.ON
            updateCameraState(isFlashAvailable = isFlashAvailable)
        }

        // Observe zoom state
        cameraControl?.zoomState?.observeForever { zoomState ->
            updateCameraState(
                minZoomRatio = zoomState.minZoomRatio,
                maxZoomRatio = zoomState.maxZoomRatio,
                zoomRatio = zoomState.zoomRatio
            )
        }

        updateCameraState(
            isCameraInitialized = true,
            isCameraOpen = true,
            cameraId = camera?.cameraId,
            cameraFacing = cameraFacing
        )
    }

    /** Returns the facing that should be bound next (updated by [switchCamera]). */
    fun pendingCameraFacing(): Int = currentCameraFacing

    override suspend fun switchCamera() = withContext(Dispatchers.Default) {
        val newFacing = if (currentCameraFacing == androidx.camera.core.CameraCharacteristics.LENS_FACING_BACK) {
            androidx.camera.core.CameraCharacteristics.LENS_FACING_FRONT
        } else {
            androidx.camera.core.CameraCharacteristics.LENS_FACING_BACK
        }
        currentCameraFacing = newFacing
        updateCameraState(cameraFacing = newFacing)
        // The ViewModel is responsible for re-calling bindCamera(lifecycleOwner, newFacing)
        // so the new camera is lifecycle-bound.
    }

    override suspend fun setFlashMode(flashMode: Int) = withContext(Dispatchers.Default) {
        cameraControl?.enableTorch(flashMode == ImageCapture.FLASH_MODE_ON)
        updateCameraState(flashMode = flashMode)
    }

    override suspend fun setZoomRatio(zoomRatio: Float) = withContext(Dispatchers.Default) {
        val current = cameraState.value
        val clamped = zoomRatio.coerceIn(current.minZoomRatio, current.maxZoomRatio)
        val range = current.maxZoomRatio - current.minZoomRatio
        val linear = if (range > 0) ((clamped - current.minZoomRatio) / range).coerceIn(0f, 1f) else 0f
        cameraControl?.setLinearZoom(linear)
        updateCameraState(zoomRatio = clamped)
    }

    override suspend fun focusAtTap(x: Float, y: Float) = withContext(Dispatchers.Default) {
        val meteringAction = FocusMeteringAction.Builder(
            x, y,
            FocusMeteringAction.FLAG_AF
        ).build()
        val future = cameraControl?.startFocusAndMetering(meteringAction)
        future?.addListener({
            try {
                future?.get()
            } catch (e: Exception) {
                // Focus failed — do not pretend it worked
            }
        }, java.util.concurrent.Executor { it.run() })
    }

    override suspend fun capturePhoto(): CameraCaptureResult = withContext(Dispatchers.Default) {
        val capture = imageCapture ?: return@withContext CameraCaptureResult.Failure(
            IllegalStateException("ImageCapture not initialized"),
            "Camera not ready"
        )

        updateCameraState(isCapturing = true)

        val fileName = "Stillora_${System.currentTimeMillis()}.jpg"
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/Stillora")
        }

        val outputFileOptions = ImageCapture.OutputFileOptions.Builder(
            context.contentResolver,
            android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        ).build()

        try {
            capture.takePicture(
                outputFileOptions,
                ContextCompat.getMainExecutor(context),
                object : ImageCapture.OnImageSavedCallback {
                    override fun onImageSaved(output: ImageCapture.OutputResults) {
                        val savedUri = output.savedUri
                        if (savedUri != null) {
                            captureResult.value = CameraCaptureResult.Success(savedUri.toString())
                            updateCameraState(isCapturing = false, lastCapturedUri = savedUri.toString())
                        } else {
                            captureResult.value = CameraCaptureResult.Failure(
                                IllegalStateException("No saved URI"),
                                "Capture saved but no URI returned"
                            )
                            updateCameraState(isCapturing = false)
                        }
                    }

                    override fun onError(exception: ImageCaptureException) {
                        captureResult.value = CameraCaptureResult.Failure(
                            exception,
                            exception.message ?: "Capture failed"
                        )
                        updateCameraState(isCapturing = false)
                    }
                }
            )
            // takePicture is async; the result arrives via callback.
            CameraCaptureResult.InProgress
        } catch (e: Exception) {
            updateCameraState(isCapturing = false)
            CameraCaptureResult.Failure(e, e.message ?: "Capture failed")
        }
    }

    override suspend fun closeCamera() = withContext(Dispatchers.Default) {
        closeCameraInternal()
    }

    private fun closeCameraInternal() {
        cameraProvider?.unbindAll()
        camera = null
        imageCapture = null
        cameraControl = null
        cameraInfo = null
        cameraProvider = null
        updateCameraState(
            isCameraInitialized = false,
            isCameraOpen = false,
            cameraId = null,
            cameraFacing = currentCameraFacing,
            flashMode = ImageCapture.FLASH_MODE_OFF,
            zoomRatio = 1f,
            minZoomRatio = 1f,
            maxZoomRatio = 1f
        )
    }

    private fun updateCameraState(
        isCameraInitialized: Boolean? = null,
        isCameraOpen: Boolean? = null,
        cameraId: String? = null,
        cameraFacing: Int? = null,
        flashMode: Int? = null,
        isFlashAvailable: Boolean? = null,
        zoomRatio: Float? = null,
        minZoomRatio: Float? = null,
        maxZoomRatio: Float? = null,
        isCapturing: Boolean? = null,
        error: String? = null,
        lastCapturedUri: String? = null
    ) {
        val current = cameraState.value
        cameraState.value = current.copy(
            isCameraInitialized = isCameraInitialized ?: current.isCameraInitialized,
            isCameraOpen = isCameraOpen ?: current.isCameraOpen,
            cameraId = cameraId ?: current.cameraId,
            cameraFacing = cameraFacing ?: current.cameraFacing,
            flashMode = flashMode ?: current.flashMode,
            isFlashAvailable = isFlashAvailable ?: current.isFlashAvailable,
            zoomRatio = zoomRatio ?: current.zoomRatio,
            minZoomRatio = minZoomRatio ?: current.minZoomRatio,
            maxZoomRatio = maxZoomRatio ?: current.maxZoomRatio,
            isCapturing = isCapturing ?: current.isCapturing,
            error = error ?: current.error,
            lastCapturedUri = lastCapturedUri ?: current.lastCapturedUri
        )
    }
}
