# Relay

Android messenger (learning project). Kotlin, Jetpack Compose, multi-module.

## Commands
- Build: `./gradlew assembleDebug`
- Unit tests: `./gradlew test`
- Static analysis: `./gradlew detekt`

## Architecture
- Modules: `app`, `core:*`, `feature:*`, `build-logic`, `server`.
- `feature` modules depend only on `core` modules, never on other features.
- `core:model` is pure Kotlin, no Android dependencies.
- UI state: immutable data class exposed as `StateFlow` from a ViewModel and use MVI pattern
- DI: Hilt.

## Rules
- All dependencies go in `gradle/libs.versions.toml`. Never hardcode versions.
- Shared build config goes in convention plugins in `build-logic`.
- Check library versions on the web; don't use versions from memory.
- After every change, run the build and fix errors before you finish.
- Keep changes small. Explain non-obvious decisions in 1-2 sentences.