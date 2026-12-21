# Testing

## Evidence baseline

Inspected current source on 2026-12-21. Historical Gradle build and unit test tasks completed successfully per supplied project history. The developer also reported successful manual media selection. Exact historical execution counts were not independently verified, and manual results were not independently observed. Coverage measurements and concurrent stress tests have not been performed. No fresh build, unit tests, device tests or dependency resolution were run during documentation initialisation; current pass/fail status is unknown.

A historical Robolectric native-access warning under a newer JDK was considered non-blocking and intentionally deferred. Revisit if it becomes a compatibility or reliability issue.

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

Template `ExampleUnitTest` and `ExampleInstrumentedTest` also exist, asserting simple arithmetic and application package name respectively. This is a source inventory, not an executed test count. No feature-level Compose UI or storage tests are present in the inspected source.

## Validation for VEIL-006 completion (pending)

When authorised, use the wrapper with the configured SDK and JDK:

```sh
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest
```

The last task requires a connected supported device or emulator. Inspect actual reports and dependency resolution; record commands, date, tested revision/working-tree state, OS/device, counts, failures and warnings. Current Gradle changes require verification (see [Architecture](ARCHITECTURE.md#build-configuration)).

Manual checks should include mixed image/video selection; cancellation; repeated overlapping selections; removal and clear; empty state; thumbnail loading and failure; insets; TalkBack; rotation and leaving/re-entering the screen. Investigate the expected selection and URI-access behaviour after process death separately from configuration recreation. Verify at minimum API 30 and a newer supported OS, including picker availability or fallback. The current feature is a selection UI; durable import tests belong to later tickets.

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
