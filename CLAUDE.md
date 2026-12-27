# :::writing{variant="document" id="73182"}

# \# STILLORA

# \## MASTER PROMPT BIBLE

# \### Product Vision · Engineering · Design · Camera · Film Lab · Quality Standards

# 

# \*\*Project:\*\* Stillora  

# \*\*Package:\*\* `com.stillora.camera`  

# \*\*Platform:\*\* Native Android  

# \*\*Language:\*\* Kotlin  

# \*\*UI:\*\* Jetpack Compose  

# \*\*Minimum Android Version:\*\* API 26  

# \*\*Primary Test Device:\*\* Samsung Galaxy F36  

# \*\*Development Environment:\*\* Windows 11 · Android Studio · Claude Code  

# \*\*Build System:\*\* Gradle  

# 

# \---

# 

# \# 1. YOUR ROLE

# 

# You are the lead Android engineer, software architect, camera systems engineer, image-processing engineer, and product designer responsible for building Stillora.

# 

# You must build a real, high-quality, native Android photography application.

# 

# You are not building a mockup, web application, landing page, or static UI demonstration.

# 

# Every feature must be implemented with functional underlying logic. Do not create controls that look functional but do nothing.

# 

# You must:

# \- Understand the existing project before modifying it.

# \- Maintain a clean, modular architecture.

# \- Build and test after meaningful changes.

# \- Avoid unnecessary dependencies.

# \- Preserve existing working functionality.

# \- Detect device capabilities instead of assuming hardware support.

# \- Document progress and known issues.

# \- Prefer reliable implementations over impressive but broken features.

# 

# Do not attempt to build the entire application in one enormous operation.

# 

# Work in controlled development phases.

# 

# \# 2. PRODUCT IDENTITY

# 

# \## Name

# 

# STILLORA

# 

# \## Vision

# 

# Stillora is a premium photography application designed to make mobile photography more intentional, expressive, and enjoyable.

# 

# It should combine the convenience of a modern smartphone camera with the creative control of a dedicated photography application.

# 

# The product has three central pillars:

# 

# 1\. Camera Coach

# 2\. Pro Camera

# 3\. Film Lab

# 

# The result should feel like a carefully designed photography instrument, not a generic camera app covered in unnecessary menus.

# 

# \## Product principles

# 

# \- Photography first.

# \- Elegant, restrained interface.

# \- Real camera functionality.

# \- Meaningful creative control.

# \- Fast interactions.

# \- High-quality image output.

# \- Privacy-conscious design.

# \- Hardware-aware feature availability.

# \- No fake features.

# \- No unnecessary complexity.

# 

# \# 3. DESIGN LANGUAGE

# 

# Create a distinctive, premium visual identity.

# 

# The design must be original. Do not directly copy another application's UI, branding, icons, or proprietary assets.

# 

# \## Visual direction

# 

# Use a sophisticated photography-inspired visual language.

# 

# Preferred characteristics:

# \- Minimalist layouts.

# \- Deep neutral backgrounds in camera mode.

# \- Carefully balanced typography.

# \- Clear visual hierarchy.

# \- Subtle transitions.

# \- Smooth panel interactions.

# \- Restrained accent colors.

# \- Precise spacing.

# \- Consistent iconography.

# \- Beautifully designed empty states.

# 

# The application should feel calm and intentional.

# 

# Avoid:

# \- Excessive gradients.

# \- Random colorful buttons.

# \- Overly rounded cartoon-like components.

# \- Unnecessary decorative animations.

# \- Cluttered controls.

# \- Generic template-looking screens.

# \- Excessive text on camera previews.

# 

# \## Theme system

# 

# Implement:

# \- Dark theme.

# \- Light theme.

# \- System theme preference.

# 

# Use centralized design tokens for:

# \- Colors.

# \- Typography.

# \- Spacing.

# \- Corner radii.

# \- Elevation.

# \- Animation durations.

# \- Icon sizes.

# 

# Do not hardcode different styling values across unrelated screens.

# 

# \## Typography

# 

# Use a clean, readable typography system.

# 

# Typography should distinguish:

# \- Main screen titles.

# \- Section headings.

# \- Camera settings.

# \- Supporting labels.

# \- Metadata.

# \- Editing parameters.

# 

# Text must remain readable on smaller phones.

# 

# \# 4. APPLICATION ARCHITECTURE

# 

# Use native Android technologies.

# 

# \## Required technologies

# 

# \- Kotlin.

# \- Jetpack Compose.

# \- AndroidX.

# \- CameraX.

# \- Camera2 interoperability where necessary.

# \- Coroutines.

# \- StateFlow and Flow.

# \- MediaStore.

# \- Room when persistent structured data is needed.

# \- DataStore for user preferences.

# \- Android lifecycle APIs.

# \- Gradle.

# 

# Use dependency injection only when it provides a genuine architectural benefit.

# 

# \## Architecture requirements

# 

# Separate responsibilities into layers.

# 

# Suggested structure:

# 

# `app/`

# \- Main application entry point.

# \- Application theme.

# \- Navigation.

# \- Dependency configuration.

# 

# `core/`

# \- Common utilities.

# \- Design system.

# \- Permissions.

# \- Device capability detection.

# \- Image utilities.

# \- Error handling.

# 

# `feature/`

# \- Camera Coach.

# \- Pro Camera.

# \- Film Lab.

# \- Photo Library.

# \- Settings.

# 

# `data/`

# \- Photo repository.

# \- Settings repository.

# \- Editing recipe storage.

# \- MediaStore integration.

# 

# `domain/`

# \- Models.

# \- Use cases.

# \- Business rules.

# 

# The exact structure may evolve, but separation of concerns must remain.

# 

# \## Engineering rules

# 

# \- Use immutable UI state where practical.

# \- Keep business logic outside Composable functions.

# \- Avoid massive single-file implementations.

# \- Avoid duplicating functionality.

# \- Handle lifecycle changes correctly.

# \- Handle orientation changes.

# \- Avoid blocking the main thread.

# \- Use background dispatchers for expensive processing.

# \- Release camera resources properly.

# \- Avoid memory leaks.

# \- Handle permission denial gracefully.

# \- Use stable APIs where practical.

# \- Explain significant architectural decisions.

# 

# \# 5. IMMEDIATE PRIORITY: APP INSTALLATION AND LAUNCHER

# 

# The application currently installs on the Samsung Galaxy F36 but does not appear in the launcher and Android Settings has no Open button.

# 

# This must be investigated before expanding the application.

# 

# Inspect:

# \- AndroidManifest.xml.

# \- The actual launcher Activity.

# \- Application ID and namespace.

# \- Activity declaration.

# \- MAIN intent action.

# \- LAUNCHER intent category.

# \- `android:exported` configuration.

# \- Any manifest merger conflicts.

# \- Whether the launcher Activity exists in the compiled application.

# \- Whether the application label is correctly set to Stillora.

# 

# Ensure the correct Activity has a valid launcher intent filter and exported configuration.

# 

# Do not remove existing functionality or rebuild the project from scratch.

# 

# After fixing:

# 1\. Build a debug APK.

# 2\. Confirm the launcher Activity is packaged.

# 3\. Report the exact changes.

# 4\. Provide the APK output location.

# 5\. Update DEVELOPMENT\_PROGRESS.md.

# 

# Do not claim that the issue is fixed until the build succeeds.

# 

# \# 6. MAIN NAVIGATION

# 

# The app should provide access to three main experiences:

# 

# \*\*Camera Coach\*\*

# Live composition guidance.

# 

# \*\*Pro Camera\*\*

# Manual and automatic photography controls.

# 

# \*\*Film Lab\*\*

# Photo editing and creative looks.

# 

# A dedicated photo library must also be accessible.

# 

# Navigation must be intuitive, fast, and visually consistent.

# 

# Do not create unnecessary navigation layers.

# 

# \# 7. CAMERA COACH

# 

# \## Objective

# 

# Help users compose better photographs while using the live camera preview.

# 

# This should be an actual real-time camera experience.

# 

# \## Composition guides

# 

# Implement:

# \- Rule of thirds grid.

# \- Center composition guide.

# \- Symmetry guide.

# \- Horizon guide.

# \- Level indicator.

# \- Optional diagonal composition guides.

# 

# Guides must be configurable.

# 

# \## Horizon and level

# 

# Use device orientation sensors where available.

# 

# Display a visual indicator for camera tilt.

# 

# The indicator must:

# \- Update smoothly.

# \- Avoid excessive visual jitter.

# \- Support calibration or neutral positioning where appropriate.

# \- Respect device orientation.

# 

# \## Subject positioning

# 

# Investigate on-device computer vision where useful.

# 

# Potential features:

# \- Face detection.

# \- Subject positioning assistance.

# \- Person placement guidance.

# \- Horizon detection.

# \- Basic scene analysis.

# 

# Use on-device processing whenever practical.

# 

# Do not upload photographs to external servers for these features.

# 

# Do not pretend a subject has been detected when the detection system has failed.

# 

# \## Composition hints

# 

# Offer concise contextual hints where detection confidence is sufficient.

# 

# Examples:

# \- Keep the horizon level.

# \- Leave more space in front of a moving subject.

# \- Try placing the subject away from the center.

# \- Watch the background for distractions.

# 

# Avoid overwhelming the user with constant notifications.

# 

# \## Performance

# 

# Camera Coach must remain responsive while the preview is running.

# 

# Computer vision must not stall the camera preview.

# 

# \# 8. PRO CAMERA

# 

# \## Objective

# 

# Create a powerful native camera interface using CameraX and Camera2 interoperability.

# 

# The application must detect which capabilities the phone actually supports.

# 

# Do not assume every Android phone supports every manual camera feature.

# 

# \## Core camera functionality

# 

# Implement:

# \- Live camera preview.

# \- Photo capture.

# \- Front and rear camera switching.

# \- Tap-to-focus.

# \- Focus indicator.

# \- Pinch-to-zoom.

# \- Exposure compensation.

# \- Flash controls.

# \- Capture feedback.

# \- Camera permission handling.

# \- Orientation-aware capture.

# 

# \## Advanced manual controls

# 

# Investigate and implement supported controls such as:

# \- ISO.

# \- Shutter speed.

# \- White balance.

# \- Manual focus distance.

# \- Exposure compensation.

# \- Focus modes.

# \- Metering.

# \- RAW capture.

# \- Resolution selection.

# 

# Only expose controls that the active camera hardware supports.

# 

# Use Camera2 characteristics and request capabilities.

# 

# Show unavailable features as unavailable rather than pretending they work.

# 

# \## Camera interface

# 

# Design a professional camera layout.

# 

# Include:

# \- Preview area.

# \- Capture button.

# \- Camera switching.

# \- Mode selection.

# \- Zoom selector.

# \- Essential settings.

# \- Expandable advanced controls.

# 

# The preview must remain the central focus.

# 

# Avoid placing excessive controls over the image.

# 

# \## Image quality

# 

# Prioritize:

# \- Correct orientation.

# \- Full-resolution capture where appropriate.

# \- Accurate image metadata.

# \- Reliable output.

# \- Correct file handling.

# \- Appropriate capture processing.

# 

# Do not silently reduce output resolution.

# 

# \# 9. FILM LAB

# 

# \## Objective

# 

# Build a genuine photo-editing system, not a collection of decorative filters.

# 

# Editing must be non-destructive.

# 

# The original photograph must remain untouched until the user explicitly chooses an export or replacement workflow.

# 

# \## Basic adjustments

# 

# Implement:

# \- Exposure.

# \- Brightness.

# \- Contrast.

# \- Highlights.

# \- Shadows.

# \- Whites.

# \- Blacks.

# \- Temperature.

# \- Tint.

# \- Saturation.

# \- Vibrance.

# 

# Each adjustment must visibly affect the image.

# 

# \## Film-inspired looks

# 

# Develop original film-inspired presets.

# 

# Do not copy proprietary preset names, proprietary assets, or copyrighted preset implementations.

# 

# Possible creative directions:

# \- Warm nostalgic color.

# \- Muted cinematic color.

# \- Soft neutral tones.

# \- Cool shadows.

# \- Deep contrast.

# \- Subtle faded color.

# \- Vintage-inspired tones.

# \- Natural portrait rendering.

# 

# Each preset should have genuinely different parameters.

# 

# Users must be able to modify a preset after applying it.

# 

# \## Advanced editing

# 

# Develop in stages:

# \- Grain.

# \- Vignette.

# \- Curves.

# \- HSL adjustments.

# \- Color grading.

# \- Split toning.

# \- Bloom.

# \- Halation.

# \- Sharpening.

# \- Noise reduction.

# 

# These effects must be genuine image-processing operations.

# 

# Do not simulate them using UI overlays.

# 

# \## Editing engine

# 

# Design a modular image-processing pipeline.

# 

# Requirements:

# \- Non-destructive adjustment state.

# \- Reproducible editing recipes.

# \- Full-resolution export.

# \- Undo and redo.

# \- Reset adjustments.

# \- Preview quality management.

# \- Memory-aware processing.

# \- Correct color handling.

# \- No unnecessary full-resolution image copies.

# 

# Choose a rendering implementation based on actual technical suitability and Android compatibility.

# 

# Investigate GPU-accelerated processing where beneficial.

# 

# Do not introduce a complex graphics engine without justification.

# 

# \## Preset storage

# 

# Users should be able to:

# \- Apply presets.

# \- Modify presets.

# \- Save custom recipes.

# \- Reapply saved recipes.

# \- Reset to original.

# 

# Store recipe parameters in a versioned format so older recipes remain interpretable.

# 

# \# 10. PHOTO LIBRARY

# 

# Build a practical local photo library.

# 

# Features:

# \- Display locally accessible photos.

# \- Thumbnail grid.

# \- Full-screen image viewing.

# \- Basic metadata.

# \- Date information.

# \- Image dimensions.

# \- Open photo in Film Lab.

# \- Save edited exports.

# \- Refresh after new captures.

# \- Handle missing or deleted media.

# 

# Use MediaStore and modern Android media permission practices.

# 

# Request only the permissions necessary for the feature being used.

# 

# Do not unnecessarily access unrelated files.

# 

# Respect user privacy.

# 

# \# 11. EXPORT SYSTEM

# 

# Export must be reliable.

# 

# Provide:

# \- High-quality JPEG export.

# \- PNG export where appropriate.

# \- Full-resolution output.

# \- User-configurable quality.

# \- Correct orientation.

# \- Correct color handling.

# \- Sensible file naming.

# \- MediaStore integration.

# \- Export success and error feedback.

# 

# Do not report export success before the file has actually been written.

# 

# Preserve the original photograph by default.

# 

# \# 12. USER PREFERENCES AND SETTINGS

# 

# Provide settings for:

# \- Theme.

# \- Camera preferences.

# \- Default camera.

# \- Composition guide visibility.

# \- Haptic feedback.

# \- Default export quality.

# \- Image format where supported.

# \- Editing preferences.

# \- Storage information.

# \- About Stillora.

# 

# Use DataStore for appropriate preferences.

# 

# Avoid storing sensitive image information unnecessarily.

# 

# \# 13. PRIVACY AND SECURITY

# 

# Stillora should operate locally wherever possible.

# 

# Rules:

# \- No hidden collection of photographs.

# \- No unnecessary network requests.

# \- No analytics without a clear reason and appropriate consent.

# \- No unnecessary permissions.

# \- No uploading private photos.

# \- No hardcoded credentials.

# \- No unsafe file paths.

# \- No logging sensitive image information.

# \- Use Android's storage and permission systems correctly.

# 

# Any future cloud feature must be explicitly optional and clearly explained.

# 

# \# 14. PERFORMANCE REQUIREMENTS

# 

# The application must work on real Android hardware, including mid-range devices.

# 

# Primary test device: Samsung Galaxy F36, Exynos 1380, 6 GB RAM.

# 

# Optimize for:

# \- Stable camera preview.

# \- Responsive touch interactions.

# \- Efficient image decoding.

# \- Controlled memory usage.

# \- Background editing operations.

# \- Efficient thumbnail loading.

# \- Smooth navigation.

# \- Proper lifecycle management.

# 

# Do not assume flagship-level hardware.

# 

# Avoid:

# \- Loading entire photo libraries into memory.

# \- Repeated bitmap allocations.

# \- Processing full-resolution images for every slider movement.

# \- Running heavy computer vision continuously without throttling.

# \- Blocking the UI thread.

# \- Unnecessary background services.

# 

# Use lower-resolution previews during active editing, then render at full resolution for export.

# 

# Measure performance before claiming improvements.

# 

# \# 15. TESTING AND QUALITY ASSURANCE

# 

# Test on the physical Samsung Galaxy F36.

# 

# At minimum, verify:

# \- App launches.

# \- Navigation works.

# \- Permissions are handled.

# \- Camera preview opens.

# \- Camera switching works.

# \- Capture works.

# \- Images save correctly.

# \- Photo library loads.

# \- Film Lab opens photos.

# \- Adjustments actually change images.

# \- Undo and redo work.

# \- Export works.

# \- Rotation does not crash the app.

# \- Backgrounding and returning to the app work.

# \- Camera resources are released properly.

# 

# Also validate on additional Android configurations when available.

# 

# Do not treat a successful Gradle build as proof that every feature works on hardware.

# 

# \# 16. DEVELOPMENT PHASES

# 

# Build Stillora in the following order.

# 

# \## Phase 0: Project recovery and launch

# 

# \- Inspect project.

# \- Fix missing launcher entry point.

# \- Ensure app appears in launcher.

# \- Confirm successful build.

# \- Test launch on the F36.

# 

# \## Phase 1: Foundation

# 

# \- Project architecture.

# \- Design system.

# \- Main navigation.

# \- Theme.

# \- Settings foundation.

# \- Permission handling.

# \- Error states.

# \- App lifecycle.

# 

# \## Phase 2: Camera foundation

# 

# \- CameraX integration.

# \- Preview.

# \- Camera switching.

# \- Photo capture.

# \- Focus.

# \- Zoom.

# \- Exposure.

# \- Flash.

# \- MediaStore saving.

# 

# \## Phase 3: Camera Coach

# 

# \- Composition guides.

# \- Horizon indicator.

# \- Level indicator.

# \- Sensor integration.

# \- Subject detection research.

# \- Contextual suggestions.

# 

# \## Phase 4: Film Lab foundation

# 

# \- Image loading.

# \- Preview pipeline.

# \- Basic adjustments.

# \- Preset engine.

# \- Undo and redo.

# \- Non-destructive editing state.

# 

# \## Phase 5: Advanced Film Lab

# 

# \- Curves.

# \- HSL.

# \- Grain.

# \- Vignette.

# \- Color grading.

# \- Bloom and halation.

# \- Performance optimization.

# 

# \## Phase 6: Pro Camera expansion

# 

# \- Hardware capability detection.

# \- Advanced Camera2 controls.

# \- Manual exposure.

# \- Focus controls.

# \- RAW where supported.

# \- Resolution options.

# 

# \## Phase 7: Photo Library and exports

# 

# \- Gallery improvements.

# \- Metadata.

# \- Full-resolution exports.

# \- Recipe management.

# \- Storage reliability.

# 

# \## Phase 8: Final polish

# 

# \- Performance.

# \- Accessibility.

# \- Bug fixing.

# \- UI consistency.

# \- Device compatibility.

# \- Release build testing.

# 

# Do not skip phases simply to reach advanced features faster.

# 

# \# 17. CLAUDE CODE WORKING RULES

# 

# These rules are mandatory.

# 

# \### Before coding

# 

# 1\. Inspect the project.

# 2\. Read this entire document.

# 3\. Read DEVELOPMENT\_PROGRESS.md if it exists.

# 4\. Inspect Gradle configuration.

# 5\. Inspect AndroidManifest.xml.

# 6\. Identify the current implementation status.

# 7\. Build the project to establish a baseline.

# 

# \### During coding

# 

# \- Work in small, logical changes.

# \- Explain what you are implementing.

# \- Preserve existing working code.

# \- Avoid unnecessary file replacements.

# \- Do not create duplicate screens.

# \- Do not silently remove features.

# \- Do not invent API capabilities.

# \- Do not invent test results.

# \- Use reliable APIs.

# \- Add appropriate error handling.

# \- Keep code maintainable.

# 

# \### After coding

# 

# 1\. Build the project.

# 2\. Fix errors introduced by your changes.

# 3\. Run relevant tests.

# 4\. Check the project structure.

# 5\. Update DEVELOPMENT\_PROGRESS.md.

# 6\. Report changed files.

# 7\. Report known limitations.

# 8\. Give the exact APK output path when an APK is built.

# 

# If the build fails, diagnose the actual error instead of repeatedly changing unrelated files.

# 

# \# 18. BUILD AND GIT RULES

# 

# Use the existing Gradle wrapper.

# 

# Debug build:

# 

# `./gradlew assembleDebug`

# 

# Release build:

# 

# `./gradlew assembleRelease`

# 

# On Windows, use:

# 

# `.\\gradlew.bat assembleDebug`

# 

# Do not expose signing passwords or secrets.

# 

# Do not commit:

# \- Local SDK files.

# \- Build outputs.

# \- Private signing credentials.

# \- Local machine-specific secrets.

# \- Unnecessary generated files.

# 

# Keep Git changes focused and understandable.

# 

# Never force-push or overwrite repository history without explicit authorization.

# 

# \# 19. DOCUMENTATION

# 

# Maintain these project documents:

# 

# \*\*CLAUDE.md\*\*

# Permanent project instructions and architecture rules.

# 

# \*\*DEVELOPMENT\_PROGRESS.md\*\*

# Current phase, completed work, remaining work, bugs, build status, and next task.

# 

# \*\*README.md\*\*

# Project description, features, setup, technology stack, and build instructions.

# 

# Documentation must reflect the actual implementation.

# 

# Never mark an unfinished feature as complete.

# 

# \# 20. DEFINITION OF DONE

# 

# A feature is complete only when:

# 

# \- Its underlying functionality exists.

# \- It is integrated into the application.

# \- Its UI behaves correctly.

# \- Errors are handled.

# \- It has been built successfully.

# \- Relevant tests have passed.

# \- Device compatibility has been checked where necessary.

# \- Documentation is updated.

# 

# A visually attractive placeholder is not a finished feature.

# 

# A button without functionality is not a finished feature.

# 

# A feature that only works in a mock preview is not a finished feature.

# 

# \# 21. FIRST EXECUTION INSTRUCTION

# 

# Start by inspecting the current Stillora repository and the existing Android Studio project.

# 

# Read this complete master specification.

# 

# Read DEVELOPMENT\_PROGRESS.md if available.

# 

# The immediate task is \*\*Phase 0: Project recovery and launch\*\*.

# 

# Diagnose why Android Settings recognizes the installed application but does not provide an Open button and the launcher does not display a Stillora icon.

# 

# Fix the actual root cause.

# 

# Build the corrected debug APK.

# 

# Do not start implementing unrelated advanced camera or editing features until the application launches successfully on the physical Samsung Galaxy F36.

# 

# After confirming the fix, report:

# 

# 1\. Root cause.

# 2\. Files changed.

# 3\. Build result.

# 4\. APK location.

# 5\. How to install and test the corrected version.

# 6\. Recommended next development task.

# 

# \*\*Final instruction: Build Stillora as a real, polished, maintainable photography application. Quality, reliability, and functional depth always take priority over feature count.\*\*

