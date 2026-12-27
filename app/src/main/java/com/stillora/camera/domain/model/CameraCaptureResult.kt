package com.stillora.camera.domain.model

/**
 * Result of a photo capture operation.
 */
sealed class CameraCaptureResult {
    data class Success(val savedUri: String) : CameraCaptureResult()
    data class Failure(val exception: Exception, val message: String) : CameraCaptureResult()
    object InProgress : CameraCaptureResult()
}
