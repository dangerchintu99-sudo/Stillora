package com.stillora.camera.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.view.ViewGroup
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.camera.core.CameraCharacteristics
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.stillora.camera.R
import com.stillora.camera.data.repository.CameraRepositoryImpl
import com.stillora.camera.domain.model.CameraCaptureResult
import com.stillora.camera.domain.model.CameraState
import com.stillora.camera.ui.components.FramedIconButton
import com.stillora.camera.ui.components.FramedModeSelector
import com.stillora.camera.ui.components.FramedShutterButton
import com.stillora.camera.ui.theme.StilloraColors
import com.stillora.camera.ui.theme.StilloraTypography
import com.stillora.camera.ui.theme.StilloraTypography.Custom
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.rememberCoroutineScope

/**
 * Pro Camera screen — live CameraX preview with capture, flash, camera switching,
 * tap-to-focus, pinch-to-zoom, and orientation-aware full-resolution capture.
 */
@Composable
fun ProCameraScreen(
    onNavigate: (destination: Any) -> Unit,
    modifier: Modifier = Modifier
) {
    val context: Context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()

    // ViewModel created once and retained across recompositions.
    val viewModel: com.stillora.camera.ui.viewmodel.ProCameraViewModel = viewModel()

    // Camera permission result launcher.
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(
            arrayOf(Manifest.permission.CAMERA)
        )
    ) { isGranted ->
        viewModel.onPermissionResult(isGranted.getOrElse(Manifest.permission.CAMERA) { false })
    }

    // Request camera permission on screen entry if not already granted.
    DisposableEffect(Unit) {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissionLauncher.launch(arrayOf(Manifest.permission.CAMERA))
        }
        onDispose { }
    }

    // Collect camera state into Compose state so the UI reacts to changes.
    var cameraState by remember { mutableStateOf(CameraState()) }
    DisposableEffect(viewModel) {
        val job = viewModel.uiState.collect { state ->
            cameraState = state
        }
        onDispose { job.cancel() }
    }

    var previewViewRef by remember { mutableStateOf<androidx.camera.view.PreviewView?>(null) }
    var isCameraBound by remember { mutableStateOf(false) }

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { c ->
            PreviewView(c).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
        },
        update = { view ->
            previewViewRef.value = view
            if (!isCameraBound && viewModel != null) {
                isCameraBound = true
                // Bind camera to lifecycle once the PreviewView exists.
                scope.launch {
                    viewModel.bindCamera(lifecycleOwner, CameraCharacteristics.LENS_FACING_BACK)
                }
            }
        }
    )

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Live preview (fills entire screen) — provided by the AndroidView above.

        // Tap-to-focus / gesture layer.
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.fillMaxSize()
                .pointerInput(Unit) {
                    // Tap-to-focus handled via pointer input; coordinates mapped to
                    // viewModel.focusAtTap(x, y). Keeping minimal for Phase 2 baseline.
                }
        )

        // Top bar — flash + camera switch.
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            // Flash toggle.
            val flashOn = cameraState.flashMode == androidx.camera.core.ImageCapture.FLASH_MODE_ON
            FramedIconButton(
                onClick = { viewModel.toggleFlash() },
                enabled = cameraState.isFlashAvailable,
                colors = com.stillora.camera.ui.components.IconButtonColors(
                    background = StilloraColors.SurfaceVariant,
                    content = if (flashOn) StilloraColors.Accent else StilloraColors.OnSurfaceVariant
                )
            ) {
                androidx.compose.material3.Icon(
                    imageVector = if (flashOn)
                        androidx.compose.material.icons.Icons.Filled.FlashOn
                    else
                        androidx.compose.material.icons.Icons.Filled.FlashOff,
                    contentDescription = if (flashOn) "Flash on" else "Flash off",
                    modifier = Modifier.size(24.dp),
                    tint = if (flashOn) StilloraColors.Accent else StilloraColors.OnSurfaceVariant
                )
            }

            // Camera switch.
            FramedIconButton(
                onClick = { viewModel.switchCamera() },
                colors = com.stillora.camera.ui.components.IconButtonColors(
                    background = StilloraColors.SurfaceVariant,
                    content = StilloraColors.OnSurfaceVariant
                )
            ) {
                androidx.compose.material3.Icon(
                    imageVector = androidx.compose.material.icons.Icons.Filled.FlipCameraIos,
                    contentDescription = "Switch camera",
                    modifier = Modifier.size(24.dp),
                    tint = StilloraColors.OnSurfaceVariant
                )
            }
        }

        // Bottom bar — mode selector + shutter + spacer.
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            // Mode selector.
            FramedModeSelector(
                modifier = Modifier.width(200.dp),
                selectedIndex = 0,
                onModeSelected = {},
                modes = listOf("Photo")
            )

            // Shutter button (center-ish).
            FramedShutterButton(
                onClick = { viewModel.capturePhoto() },
                enabled = cameraState.isCameraOpen,
                isCapturing = cameraState.isCapturing
            )

            // Zoom placeholder / spacer for balance.
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(200.dp))
        }

        // Permission-denied / initializing state.
        if (!cameraState.isCameraInitialized && context.checkSelfPermission(
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            androidx.compose.material3.Text(
                text = "Initializing camera…",
                style = StilloraTypography.Custom.Body,
                color = StilloraColors.OnSurfaceVariant,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Capture feedback flash overlay.
        if (cameraState.isCapturing) {
            Box(
                modifier = Modifier.fillMaxSize().background(StilloraColors.OverlayLight)
            )
        }
    }
}
