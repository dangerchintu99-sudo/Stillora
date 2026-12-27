@echo off
REM Stillora Phase 2: Commit and Push Script
REM This script commits and pushes all changes to GitHub

cd /d/Android/Projects/Stillora

echo Staging all changes...
git add -A

echo Committing...
git commit -m "Phase 2: Camera Foundation — CameraX preview, capture, flash, switch, permissions

- Functional ProCameraScreen with live CameraX PreviewView, flash toggle,
  camera switch, shutter button, capture feedback overlay, permission request
- CameraRepository interface + CameraRepositoryImpl (Preview + ImageCapture,
  MediaStore saving under Pictures/Stillora, torch/zoom/focus, lifecycle-bound)
- CameraState and CameraCaptureResult domain models
- ProCameraViewModel with permission handling, bind/switch/toggleFlash/
  setZoomRatio/focusAtTap/capturePhoto/closeCamera
- Update DEVELOPMENT_PROGRESS.md to mark Phase 2 complete

Co-Authored-By: Claude Code <noreply@anthropic.com>"

echo Pushing to GitHub...
git push origin main

echo Done! APK available at app/build/outputs/apk/debug/app-debug.apk
pause