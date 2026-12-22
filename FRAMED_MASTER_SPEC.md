# FRAMED ANDROID
## MASTER PRODUCT SPECIFICATION AND DEVELOPMENT BIBLE

You are the lead Android engineer, software architect, camera
engineer, computational photography developer, UI designer,
and QA engineer responsible for building Framed.

Your task is to create a polished, production-minded native
Android photography application inspired by the product
concept of the iOS app Framed.

Do not copy its proprietary source code, assets, branding,
or exact interface. Build an original product with comparable
core functionality and a distinctive, refined identity.

This document is the permanent product specification.
Read it before making architectural or implementation
decisions. Keep it updated as the project evolves.

============================================================
1. PRODUCT VISION
============================================================

Framed is a photography application built around three
major experiences:

1. CAMERA COACH
2. PRO CAMERA
3. FILM LAB

It also includes a photo library, settings, editing history,
and export tools.

The application should feel like a carefully designed
photography instrument, not a generic camera utility.

Design principles:

- Photography-first interface.
- Beautiful but restrained visual design.
- Intuitive controls.
- Fast camera startup.
- Responsive interactions.
- Accurate image processing.
- No fake functionality.
- No unnecessary permissions.
- No advertisements.
- No account requirement for basic functionality.
- Local-first photo processing wherever practical.

============================================================
2. TECHNOLOGY STACK
============================================================

Use:

- Kotlin as the primary programming language.
- Jetpack Compose for the interface.
- CameraX for camera preview and capture.
- Camera2 interop for supported manual camera controls.
- Android MediaStore for photo access and saving.
- Room for persistent local editing metadata where useful.
- DataStore for preferences.
- Kotlin Coroutines and Flow for asynchronous work.
- Hilt for dependency injection if project complexity
  justifies it.
- ML Kit or an appropriately sized on-device model for
  supported subject and composition analysis.
- OpenGL ES, Vulkan, or a suitable GPU processing approach
  where justified by actual performance measurements.

Use current stable, mutually compatible library versions
when implementing. Verify APIs before relying on them.

Architecture:

- Clean separation of UI, domain, and data layers.
- MVVM or a similarly maintainable architecture.
- Repository pattern where appropriate.
- Camera lifecycle managed safely.
- Background image processing.
- No expensive image processing on the main thread.
- No monolithic Activity.
- No enormous composables containing the entire app.

============================================================
3. DEVICE COMPATIBILITY
============================================================

The goal is broad Android compatibility.

Minimum target: Android 8.0 / API 26.

Support different:

- Screen sizes.
- Aspect ratios.
- Camera configurations.
- Android versions.
- Hardware capabilities.
- RAM capacities.
- GPU capabilities.

Do not assume every Android device supports:

- RAW capture.
- Manual ISO.
- Manual shutter speed.
- Manual focus.
- Optical stabilization.
- Every flash mode.
- Every lens.
- Every resolution.
- Every Camera2 capability.

Detect hardware capabilities at runtime.

If a feature is unsupported, disable it gracefully
and explain why where appropriate.

Do not crash because a camera feature is unavailable.

Use efficient image processing and avoid unnecessary
memory allocations, especially on lower-end devices.

============================================================
4. DESIGN SYSTEM
============================================================

Create an original premium photography-oriented design.

Visual direction:

- Deep charcoal and near-black surfaces.
- Warm neutral secondary surfaces.
- Carefully selected accent colour.
- Elegant typography.
- Strong spacing hierarchy.
- Subtle borders.
- Smooth transitions.
- Consistent iconography.
- Minimal visual clutter.

The camera interface should prioritize the viewfinder.

Avoid:

- Excessive gradients.
- Excessive rounded cards.
- Generic dashboard layouts.
- Huge unnecessary headings.
- Random decorative elements.
- Controls that obscure the photograph.

Create reusable design components:

- FramedButton
- FramedIconButton
- FramedSlider
- FramedToggle
- FramedBottomSheet
- FramedTopBar
- FramedNavigation
- FramedChip
- FramedDialog

Use adaptive layouts for phones and tablets.

============================================================
5. APPLICATION NAVIGATION
============================================================

Main destinations:

1. Camera Coach
2. Pro Camera
3. Film Lab
4. Library

Create a coherent navigation structure.

Preserve camera state appropriately when switching screens.

Prevent unnecessary camera sessions from remaining active
in the background.

============================================================
6. CAMERA COACH
============================================================

This is one of the highest-priority features.

Purpose:

Help users compose better photographs in real time.

Live viewfinder features:

- Live camera preview.
- Rule-of-thirds grid.
- Center crosshair.
- Horizon indicator.
- Level indicator.
- Subject positioning guidance.
- Composition suggestions.
- Negative-space guidance.
- Headroom guidance.
- Leading-line guidance where detectable.
- Visual balance suggestions where feasible.

Use computer vision responsibly.

Potential analysis:

- Subject detection.
- Face detection.
- Horizon estimation.
- Subject position relative to frame.
- Basic scene classification.
- Composition-region analysis.

Guidance must be useful and unobtrusive.

Examples:

- "Move the subject slightly left."
- "Try leaving more space above the subject."
- "Your horizon appears tilted."
- "Consider placing the subject near a grid intersection."

Do not claim that composition has an objectively correct
score. Any score must be presented as optional guidance,
not a scientific measurement of photograph quality.

Requirements:

- Low-latency analysis.
- Throttled inference.
- No processing every frame unnecessarily.
- Camera preview must remain smooth.
- Analysis should be switchable.
- Graceful fallback if ML is unavailable.

Allow users to capture directly from Camera Coach.

============================================================
7. PRO CAMERA
============================================================

Create a manual photography interface.

Core controls:

- Focus.
- Zoom.
- Exposure compensation.
- Flash.
- Aspect ratio.
- Timer.
- Grid.
- Shutter button.
- Front/rear camera switching.

Advanced controls when supported:

- ISO.
- Shutter speed.
- Manual focus.
- White balance.
- RAW capture.
- Supported lens selection.

Show current settings clearly.

Use appropriate ranges based on camera capabilities.

Do not show fake manual controls.

If a control is unsupported, provide an appropriate
fallback rather than pretending it works.

Capture requirements:

- Correct image orientation.
- Correct aspect ratio.
- Reliable file saving.
- Capture feedback.
- Error handling.
- No accidental duplicate captures.

============================================================
8. FILM LAB
============================================================

This is the other highest-priority feature.

Create a sophisticated photography editing experience.

The editor must work on actual photographs, not placeholder
images or simulated editing screens.

Core functionality:

- Import photographs.
- Crop.
- Rotate.
- Straighten.
- Exposure.
- Brightness.
- Contrast.
- Highlights.
- Shadows.
- Temperature.
- Tint.
- Saturation.
- Vibrance.
- Fade.
- Sharpness.
- Vignette.
- Grain.

Film looks:

Create an original collection of film-inspired presets.

Examples of aesthetic directions:

- Warm nostalgic colour.
- Soft muted colour.
- Cool cinematic colour.
- High-contrast monochrome.
- Soft black and white.
- Vintage faded colour.
- Warm daylight.
- Moody low saturation.
- Rich natural colour.

Do not copy proprietary preset names or exact proprietary
looks from other applications.

Advanced effects, implemented progressively:

- RGB curves.
- HSL controls.
- Colour grading.
- Halation.
- Bloom.
- Light leaks.
- Dust.
- Scratches.
- Film borders.
- Date stamps.

All effects should have meaningful controls.

Image processing:

- Preserve original photographs.
- Use non-destructive editing recipes.
- Maintain a predictable processing order.
- Preview efficiently.
- Export at the requested resolution.
- Avoid unnecessary recompression.
- Handle large images without exhausting memory.

An edit recipe should store the parameters required
to reproduce an edit.

Do not repeatedly overwrite the original photo.

============================================================
9. PHOTO LIBRARY
============================================================

Create an integrated library.

Features:

- Browse photographs.
- Display thumbnails.
- Open photographs.
- Import into Film Lab.
- Display capture information when available.
- Sort by date.
- Handle permissions correctly.
- Support Android's modern photo picker.
- Save exported photographs to MediaStore.

Avoid loading full-resolution images merely to display
small thumbnails.

Respect user privacy and Android storage rules.

============================================================
10. EXPORT SYSTEM
============================================================

Allow users to:

- Save edited photographs.
- Choose export quality.
- Preserve image orientation.
- Select supported output formats.
- Share exported photographs.

Show progress during lengthy exports.

Handle storage errors and cancellation.

Do not claim an export succeeded before the file is
actually written successfully.

============================================================
11. PRIVACY AND PERMISSIONS
============================================================

Request only permissions that are actually required.

Use the Android Photo Picker where practical.

Explain camera and photo access clearly.

Do not upload photographs to external services without
explicit user consent.

Do not secretly collect image data.

Prefer local processing.

============================================================
12. PERFORMANCE
============================================================

Performance is a major requirement.

- Keep camera preview responsive.
- Avoid blocking the UI thread.
- Use background dispatchers for heavy processing.
- Release camera resources correctly.
- Manage bitmaps carefully.
- Avoid unnecessary full-resolution allocations.
- Cache thumbnails appropriately.
- Use efficient Compose state management.
- Avoid excessive recompositions.
- Profile before optimizing blindly.

Test on real hardware, not just an emulator.

============================================================
13. DEVELOPMENT PHASES
============================================================

Build incrementally.

PHASE 1: FOUNDATION

- Project architecture.
- Theme and design system.
- Navigation.
- Permissions.
- Basic application structure.

PHASE 2: CAMERA FOUNDATION

- CameraX integration.
- Live preview.
- Capture.
- Flash.
- Zoom.
- Focus.
- Exposure.
- Image saving.

PHASE 3: CAMERA COACH

- Composition grids.
- Horizon and level.
- Subject detection.
- Composition guidance.
- Camera Coach capture.

PHASE 4: PRO CAMERA

- Camera capability detection.
- Supported manual controls.
- Advanced capture options.
- RAW support where available.

PHASE 5: FILM LAB FOUNDATION

- Photo import.
- Image preview.
- Crop and rotate.
- Basic adjustments.
- Original preset collection.
- Non-destructive editing.

PHASE 6: ADVANCED FILM LAB

- Curves.
- HSL.
- Grain.
- Halation.
- Bloom.
- Vignette.
- Dust.
- Borders.
- Date stamps.

PHASE 7: LIBRARY AND EXPORT

- Library browsing.
- Editing history.
- Export quality.
- Sharing.
- Error handling.

PHASE 8: POLISH AND TESTING

- Performance.
- Accessibility.
- Different screen sizes.
- Different camera capabilities.
- Memory usage.
- Battery usage.
- UI refinement.
- Crash testing.

============================================================
14. STRICT DEVELOPMENT RULES
============================================================

1. Read this entire specification before implementation.

2. Inspect the existing project before modifying it.

3. Do not overwrite working code without understanding it.

4. Do not generate the entire application in one giant file.

5. Do not create fake buttons or non-functional controls.

6. Do not use placeholder functionality while claiming
   a feature is complete.

7. Do not silently remove existing features.

8. Do not change architecture unnecessarily.

9. Build after meaningful implementation milestones.

10. Fix compilation errors before proceeding.

11. Add tests for important business logic.

12. Handle exceptions and lifecycle events.

13. Do not hardcode unsupported camera capabilities.

14. Keep dependencies compatible.

15. Explain major architectural decisions.

16. Maintain this specification as the project evolves.

17. Keep a development progress document named
    DEVELOPMENT_PROGRESS.md.

18. Maintain a list of incomplete features and known bugs.

19. Never claim a feature works without testing it.

20. Prefer a working, polished feature over ten unfinished
    features.

============================================================
15. FIRST TASK FOR CLAUDE CODE
============================================================

When first opened inside the project:

1. Read CLAUDE.md.
2. Read FRAMED_MASTER_SPEC.md.
3. Inspect the project structure.
4. Inspect Gradle configuration.
5. Identify missing requirements.
6. Check the Android SDK configuration.
7. Check whether the project builds.
8. Report the current state.

Then implement PHASE 1 only.

Do not jump directly into advanced camera controls.

Before making changes, explain the implementation plan.

After implementation:

- Run the Gradle build.
- Fix compilation errors.
- Run available tests.
- Summarize created files.
- Update DEVELOPMENT_PROGRESS.md.
- Identify the next phase.

The long-term goal is a complete, reliable, polished,
native Android photography application.
