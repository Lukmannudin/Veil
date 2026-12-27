# Testing

## VEIL-006 validation — 2026-12-27

Validated local changes on top of `a77ebff` on macOS (arm64). The debug build and unit tests covered the gallery, activity and string resource changes. The final connected run also included the Compose BOM fix in `app/build.gradle.kts`.

| Command | Result | Coverage |
|---|---|---|
| `./gradlew --offline :app:assembleDebug :app:testDebugUnitTest` | Debug APK built. 12 passed, 0 failed, 0 skipped. | 11 GalleryViewModel tests and 1 template arithmetic test. |
| `./gradlew :app:connectedDebugAndroidTest` | 1 passed, 0 failed, 0 skipped on Pixel 6 Pro emulator, Android 17 (API 37). | `ExampleInstrumentedTest.useAppContext` checks the package name only. |

The initial connected run failed before execution because Gradle could not resolve a version for `ui-test-junit4`. Adding the same Compose BOM to `androidTestImplementation` fixed dependency resolution. The final run used the project configuration directly. Robolectric emitted a native-access warning and the connected run emitted a Protobuf `sun.misc.Unsafe` deprecation warning. Both tasks completed successfully.

### Manual checks — Pixel 7a emulator, Android 17 (API 37)

The developer reported passing the following checks:

- Select images and videos together, cancel the picker, repeat overlapping selections, remove an item and clear the selection.
- Check photo and video thumbnails, including short and large videos, and the preview error indicator.
- Check selection counts for 0, 1 and 2 items, system bar insets, TalkBack, rotation and returning to the app.

During setup, three PNGs and one video in Download had `IS_PENDING=1` in MediaStore. After a targeted rescan, all four had `IS_PENDING=0` and appeared in the system picker. The cause of the original pending state remains unknown.

### Deferred compatibility check — API 30

The developer deferred minimum-SDK validation. On API 30, record which picker or fallback opens, then repeat the manual checks above and capture any differences from API 37. Track this in [VEIL-018](ROADMAP.md). Process death and URI access after restart remain separate recovery scenarios.

## Existing tests

`app/src/test/java/com/lukmannudin/veil/feature/gallery/GalleryViewModel.kt` contains the `GalleryViewModelTest` class with JUnit and `RobolectricTestRunner`. Source inspection confirms 11 `@Test` methods covering the historical scenarios. Each uses a fresh ViewModel and assertions on observable selection state.

| Scenario | Test method |
|---|---|
| Initial empty selection | `initialState_hasEmptySelection` |
| Adding selected media | `selectMedia_addsMediaToSelection` |
| Preventing duplicates within a batch | `selectMedia_preventsDuplicatesWithinBatch` |
| Preventing duplicates across events | `selectMedia_preventsDuplicatesAcrossSelections` |
| Preserving existing selections | `selectMedia_preservesExistingSelection` |
| Handling overlapping selections | `selectMedia_handlesOverlappingSelections` |
| Empty input preserves selection | `selectMedia_withEmptyList_preservesSelection` |
| Removing selected media | `removeMedia_removesSelectedMedia` |
| Ignoring unknown URI removal | `removeMedia_withUnknownUri_preservesSelection` |
| Clearing selected media | `clearSelection_removesAllMedia` |
| Clearing already empty selection | `clearSelection_whenEmpty_remainsEmpty` |

Template `ExampleUnitTest` and `ExampleInstrumentedTest` also exist, asserting simple arithmetic and application package name respectively. The current suite has no feature-level Compose UI or storage tests.

## Future storage and recovery validation

| Ticket(s) | Focus |
|---|---|
| VEIL-007 | SAF permissions, provider capabilities, uninstall/reinstall persistence, reselectability and visibility through other apps. |
| VEIL-008/009/010 | Successful and large-file streaming, bounded memory, read/write/close errors, low storage, cancellation, partial output, invalid destination, content verification and source preservation. |
| VEIL-015/016 | Durable state transitions, interruption between each step, process death, retries, inconsistent records and files, recoverable copies. |
| VEIL-012 | Flat imported gallery, missing/corrupt entries, thumbnails, cache policy and accessibility. |
| VEIL-013/014 | Restoration verification, interruption, failure/retry, uninstall/reinstall discovery and recovery. |
| VEIL-017/011 | Platform and URI compatibility, consent accepted/denied, permission revocation, delete failure, preserved destination and both copies if denied. |
| VEIL-018 | End-to-end MVP validation and threat model checks. |

Prefer unit tests for state transitions and pure decisions; use Robolectric when Android framework types are needed and instrumentation/device testing for platform and real provider behaviour. Keep tests isolated, assert observable behaviour and use independent expected results. Introduce dependencies and stress tests where actual risks justify them. Concurrency and cancellation exercises should reinforce the learning goals during import implementation.
