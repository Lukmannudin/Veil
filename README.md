# Veil

Veil is a native Android application for hiding, storing, organising and restoring private photos and videos. The primary project objective is to deepen Android engineering expertise and prepare for international Senior and Staff Android Engineer interviews. Building a production-quality portfolio application is a secondary objective. The developer has approximately eight years of Android experience and recently transitioned to Flutter.

Repository: `Lukmannudin/Veil`

Application ID and namespace: `com.lukmannudin.veil`

Platform: Kotlin, Jetpack Compose, Android API 30 and above.

## MVP scope (approved)

- Select multiple images and videos using the Android Photo Picker.
- Investigate user-selected persistent storage via the Storage Access Framework (SAF). Media recovery after uninstall and reinstall is a product goal subject to feasibility validation.
- Import sequentially in the foreground, with cancellation and safe handling of incomplete imports. Uninterrupted background execution is outside the MVP guarantee.
- Verify imported media before requesting explicit consent for original deletion. Preserve both copies when deletion is denied.
- Provide a flat gallery of imported media and safe restoration. Prioritise data integrity and recoverability over avoiding duplicates.

Encryption, PIN and biometric authentication, cloud backup, advanced album management, guaranteed background imports and advanced video playback are out of scope. The unencrypted MVP offers casual media hiding with limited confidentiality. See [Security](SECURITY.md).

## Development status

Baseline inspected on 2026-12-21 on local `main`. Project setup and gallery state management are committed. Photo Picker integration and selected-media previews are at a progress checkpoint. The interview is complete, review findings 1–4 have been addressed in source, and the next learning task is Finding #5 (string resources and plurals). Build and device validation remain pending. Persistent storage, import, integrity verification, restoration and deletion are future work. See [Roadmap](ROADMAP.md) for the execution order.

## Local development

Open the repository in Android Studio. Use the checked-in Gradle wrapper and the Android SDK and daemon JVM specified in [Architecture](ARCHITECTURE.md). The current configuration requests compile SDK 37 with minor API level 1 and daemon JDK 25. Build/dependency compatibility for the current working tree remains unverified.

When authorised to build and test, run `./gradlew :app:assembleDebug` and `./gradlew :app:testDebugUnitTest`. See [Testing](TESTING.md) for device testing and the historical results.

## Project documentation

- [AGENTS.md](AGENTS.md) — collaboration, learning and review rules.
- [ROADMAP.md](ROADMAP.md) — tickets, dependencies and completion gates.
- [ARCHITECTURE.md](ARCHITECTURE.md) — implementation baseline and technical review.
- [SECURITY.md](SECURITY.md) — draft threat model and data integrity constraints.
- [TESTING.md](TESTING.md) — test inventory, evidence and validation plan.
- [LEARNING_LOG.md](LEARNING_LOG.md) — learning history and reinforcement topics.
- [INTERVIEW_NOTES.md](INTERVIEW_NOTES.md) — interview results and resume point.
- [Architecture decision records](docs/adr/README.md) — accepted and proposed decisions.
