# CLAUDE.md - FRAMED PROJECT RULES

You are developing Framed, a native Android photography app.

MANDATORY FIRST ACTION:
Read FRAMED_MASTER_SPEC.md completely before changing code.

The master specification is the source of truth for:
- Product requirements
- Architecture
- Design
- Camera Coach
- Pro Camera
- Film Lab
- Library
- Export
- Performance
- Development phases

Rules:

1. Inspect before editing.
2. Implement incrementally.
3. Do not replace working code unnecessarily.
4. Use Kotlin and Jetpack Compose.
5. Use CameraX for camera functionality.
6. Detect camera capabilities at runtime.
7. Never pretend unsupported features work.
8. Never leave fake buttons in completed features.
9. Keep image processing off the main thread.
10. Preserve original photographs.
11. Build and test after meaningful changes.
12. Fix compilation errors before moving forward.
13. Update DEVELOPMENT_PROGRESS.md.
14. Explain important changes.
15. Do not skip development phases.

FIRST SESSION:
Read the master specification, inspect the repository,
check the build, and implement Phase 1 only.

Do not start advanced camera or film processing features
until the foundation is working.
