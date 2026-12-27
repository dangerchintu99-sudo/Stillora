# FRAMED - DEVELOPMENT PROGRESS

## Current status
Phase 0: Project recovery and launcher fix - COMPLETED
Phase 1: Foundation - COMPLETED (design system, navigation, theme, app structure)
Phase 2: Camera Foundation - COMPLETED (CameraX preview, capture, flash, switch, tap-to-focus, zoom, permissions)
Debug APK successfully built at app/build/outputs/apk/debug/app-debug.apk

## Phases
- [x] Phase 0: Project recovery and launcher fix
- [x] Phase 1: Foundation
- [x] Phase 2: Camera Foundation
- [ ] Phase 3: Camera Coach
- [ ] Phase 4: Pro Camera
- [ ] Phase 5: Film Lab Foundation
- [ ] Phase 6: Advanced Film Lab
- [ ] Phase 7: Library and Export
- [ ] Phase 8: Polish and Testing

## Known issues
- Java 17 must be set via JAVA_HOME before each Gradle build (daemon JVM discovery issue)
- Camera permission requested on screen entry; denied state handled via UI but no settings deep-link yet
- Tap-to-focus gesture layer present but focus feedback indicator not yet rendered
- Zoom UI control present as placeholder spacer; actual zoom slider not yet wired
- Physical device testing on Samsung Galaxy F36 pending

## Development notes
Phase 0: Launcher entry point fixed - MainActivity properly exported with MAIN/LAUNCHER intent filter
Phase 1: Complete app architecture implemented with:
- Clean separation of concerns (ui, data, domain layers)
- Design system with dark/light themes
- Navigation between Camera Coach, Pro Camera, Film Lab, Library, Settings
- Core dependencies: CameraX, Compose, DataStore, Coil, Navigation

Phase 2: Camera Foundation implemented:
- CameraState, CameraCaptureResult domain models
- CameraRepository interface + CameraRepositoryImpl (CameraX Preview + ImageCapture)
- ProCameraViewModel with permission handling, bindCamera, switchCamera, toggleFlash, setZoomRatio, focusAtTap, capturePhoto, closeCamera
- ProCameraScreen: live full-screen PreviewView, flash toggle, camera switch, shutter button, capture feedback overlay, permission request, initializing state
- MediaStore image saving (PICTURES/Stillora), orientation-aware capture, lifecycle-bound camera resources

Next: Physical device testing on Samsung Galaxy F36, then Phase 3 Camera Coach composition guides.
