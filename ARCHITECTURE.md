# Architecture

Inspection baseline: 2026-12-21, local `main`, HEAD `8344c5d` (`feature(gallery): establish gallery state management and unit tests`). The prior commit is `4b729bd` (`chore: initialise Veil Android project`). Implementation descriptions refer to current local source, including unstaged changes. Runtime behaviour and dependency resolution were not executed during documentation initialisation.

## Architectural direction

| Decision (agreed) | Implementation evidence |
|---|---|
| Single application module; package by feature | `settings.gradle.kts` includes only `:app`. Gallery classes are under `feature/gallery`; shared theme under `ui/theme`. |
| MVVM with unidirectional data flow and StateFlow for screen state | `GalleryViewModel` owns selection and exposes read-only `StateFlow` through `asStateFlow()`. `GalleryUiState` is a data class with a read-only `List<Uri>` property. |
| Lifecycle-aware collection | `GalleryRoute` calls `collectAsStateWithLifecycle()`. Present in working tree. |
| Route and Screen separation, state hoisting and callbacks | `GalleryRoute` integrates ViewModel and launcher; `GalleryScreen` receives state and explicit selection, removal and clear callbacks. Present in working tree. |
| Constructor injection and manual DI initially | Agreed direction; `GalleryViewModel` currently has no dependencies and uses default `viewModel()` creation. No injection infrastructure required yet. |
| Introduce repositories/use cases when responsibilities justify them | Neither exists in current source. Additional modules, Clean Architecture layers, Hilt and Room are deferred until justified. |

Priorities are maintainability, testability, security, performance, separation of concerns and structured concurrency. See [ADRs](docs/adr/README.md).

## Current gallery flow

`MainActivity` invokes `GalleryRoute` inside `VeilTheme` and `Scaffold`. The Route collects screen state and renders `GalleryScreen`. Selection launches a remembered `ActivityResultContracts.PickMultipleVisualMedia` contract via `rememberLauncherForActivityResult` with `PickVisualMediaRequest(ImageAndVideo)`. Results call `GalleryViewModel.selectMedia`. Screen events for remove and clear also call the ViewModel, which publishes updated state back to the Route.

`GalleryViewModel.selectMedia` uses `(currentState.selectedMedia + uris).distinct()` to combine selections, preserve first-occurrence order and prevent duplicate URIs within and across batches. Remove uses list subtraction; clear supplies an empty list. All mutations use `MutableStateFlow.update` with side-effect-free state transforms. URI equality establishes selection identity only. Media content equality requires separate verification. Selection state is held in memory; durable recovery and URI permission persistence are not implemented.

`GalleryScreen` renders a count, picker and clear buttons, and a URI-keyed `LazyColumn` with `AsyncImage` previews and per-item removal. This is the selection preview, preceding the imported-media gallery (VEIL-012).

Source: [GalleryRoute](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryRoute.kt), [GalleryScreen](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt), [GalleryViewModel](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryViewModel.kt), [GalleryUiState](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryUiState.kt), [MainActivity](app/src/main/java/com/lukmannudin/veil/MainActivity.kt).

## Build configuration

Values below are declared in local configuration, not resolved dependency versions or a successful build result.

| Setting | Value |
|---|---|
| Android Gradle Plugin | 9.5.3 |
| Gradle wrapper / daemon JVM | 9.6.0 / JDK 25 |
| Kotlin Compose plugin | 2.5.0 (working tree; HEAD 2.2.10) |
| Java source/target compatibility | 11 |
| min / target / compile SDK | 30 / 37 / 37, minor API level 1 (minor level added locally) |
| Compose BOM / Activity Compose | 2026.02.01 / 1.13.0 |
| Lifecycle runtime KTX / ViewModel Compose | 2.11.1 / 2.11.1 |
| Core KTX | 1.19.1 |
| Coil Compose | 3.7.0 |
| JUnit / Robolectric | 4.13.2 / 4.18.1 |

Compose and Android resources in unit tests are enabled. Configuration cache is enabled. The build uses a version catalog plus direct dependency declarations. Local additions include ViewModel Compose, Material icons core/extended and Coil Compose. The explicit instrumentation-test BOM declaration has been removed locally. Verify resolved Compose dependencies for instrumentation tests and the availability of `collectAsStateWithLifecycle` through the actual dependency graph before completing VEIL-006.

Sources: [app build](app/build.gradle.kts), [version catalog](gradle/libs.versions.toml), [wrapper](gradle/wrapper/gradle-wrapper.properties), [daemon JVM](gradle/gradle-daemon-jvm.properties), [Gradle properties](gradle.properties).

## Planned storage architecture

SAF storage and recovery feasibility must be established before implementing destructive media operations. Initially use sequential foreground imports with main-safe streaming, cancellation and resource cleanup. Persist operation state when the workflow requires recovery. Choose implementation boundaries and persistence mechanisms after the investigation. See [Security](SECURITY.md) and [Roadmap](ROADMAP.md).

## VEIL-006 review handoff

The index contains placeholder class additions for Route and Screen. Their actual composable implementations are unstaged, alongside `MainActivity`, `app/build.gradle.kts` and `gradle/libs.versions.toml` changes. VEIL-006 is therefore locally implemented but not committed; verify the intended staged content before any authorised commit. The historical account and current source agree on the state-management API and selection behaviour. Historical build/manual results cannot establish current runtime correctness.

### Confirmed outstanding observations

Severity reflects the selection feature as currently implemented. References below use the inspected working-tree line numbers.

| Severity | Location | Problem and impact | Recommended improvement |
|---|---|---|---|
| Major | [MainActivity.kt:23–25](app/src/main/java/com/lukmannudin/veil/MainActivity.kt#L23) | Scaffold `innerPadding` is evaluated but not applied while edge-to-edge is enabled; gallery content can overlap system insets. | Apply appropriate content padding and test on device. |
| Major | [GalleryScreen.kt:139–144](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L139), [app/build.gradle.kts:56](app/build.gradle.kts#L56) | Picker allows video; the image preview path declares Coil Compose only, with no explicit video frame decoder or media-type-specific fallback. Video preview behaviour remains unverified. | Validate supported image/video inputs and implement an appropriate presentation or fallback. |
| Minor | [GalleryScreen.kt:139–144](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L139) | A placeholder is present; no explicit error UI is configured. Failed or inaccessible URI loads can leave unclear feedback. | Define meaningful loading/error states and test invalid or revoked URIs. |
| Minor | [GalleryScreen.kt:142](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L142) | Every media preview is described as `Selected image`, including potentially selected videos. | Review media-specific accessibility semantics with TalkBack. |
| Minor | [GalleryScreen.kt:75–101](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L75), [157](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L157) | Selection count and labels are hardcoded. | Introduce string/plural resources for user-visible text. |
| Minor | [MainActivity.kt:32–46](app/src/main/java/com/lukmannudin/veil/MainActivity.kt#L32) | Template greeting and preview remain; they add unrelated code. | Remove when finalising integration. |
| Nit | [MainActivity.kt:8](app/src/main/java/com/lukmannudin/veil/MainActivity.kt#L8), [GalleryScreen.kt:29](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L29) | Unused `padding` and `Color` imports. | Clean up during review. |
| Question | [GalleryScreen.kt:162–170](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L162) | One preview uses a synthetic URI and cannot validate real decoding or an empty selection. | Decide useful preview coverage (empty, populated, error); validate actual media separately. |
| Question | [GalleryScreen.kt:139–144](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L139) | No explicit sensitive-content cache policy is visible. | Investigate actual Coil cache use and set an appropriate policy before importing hidden media. See [Security](SECURITY.md). |

### Previously discussed items verified in source

- Stable list keys are present (`uri.toString()`, GalleryScreen lines 117–119).
- Decorative icons accompanying labelled buttons use `contentDescription = null` (GalleryScreen lines 83–85, 96–98, 153–155). Media preview semantics still warrant review as above.
- ActivityResultContract is remembered (GalleryRoute lines 18–20).
- A screen preview exists; additional coverage remains a review question.

These are static observations and review questions, pending the final VEIL-006 review and runtime verification.

## VEIL-006 progress checkpoint — 2026-12-21

This checkpoint supersedes the outstanding status and working-tree observations in the initial review handoff above. Findings #1–#4 have been reviewed in source:

- #1: Scaffold padding is passed through GalleryRoute to GalleryScreen's root Column. Device insets validation remains pending.
- #2: Coil Compose and Coil Video 3.7.0 are declared. Cached library source and service registration confirm automatic video decoder registration, MIME detection through ContentResolver, and scaled extraction when dimensions are available. ImageRequest uses remember(context, mediaUri) and a 1,000 ms frame request. Validate short videos and real picker URIs on device.
- #3: AsyncImage has an explicit vector error drawable. Selection and removal remain independent from thumbnail decoding.
- #4: Generic media preview accessibility description applies to photos and videos; richer metadata-aware and error semantics are deferred until media import design. Decorative button icons have no separate description.

Resume at #5: move user-facing gallery text and accessibility descriptions into Android string resources; use plurals for selected media count and validate zero, one and multiple selections. The developer will implement this. Remaining review includes template cleanup, preview coverage, cache policy discussion, dependency/build and unit/device validation. VEIL-006 stays open. No fresh build or device test was observed during this session.
