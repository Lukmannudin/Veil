# Learning log

Historical learning record initialised on 2026-12-21 from the developer's supplied learning context. Conceptual discussion, practical implementation and interview performance are distinct evidence of understanding. See [Interview notes](INTERVIEW_NOTES.md) for answer-level assessments.

## Phase 1 — Android storage and coroutines

Discussed Scoped Storage, MediaStore, SAF, ContentProvider/ContentResolver, Binder and IPC fundamentals, file descriptors, buffered streaming, large-file handling and blocking I/O. Discussed coroutine suspension, structured concurrency, cancellation, exception handling, resource cleanup, partial writes, process death, crash consistency and transactional operation concepts.

Reinforce through VEIL-007 through VEIL-010 and VEIL-015/016. Explain the provider boundary and file descriptor lifecycle, make copying main-safe, define cancellation points and resource ownership, and reason through each interruption window. Concepts have been discussed; storage implementation remains pending.

## Phase 2 — Architecture and state management

Studied MVVM, UDF, state ownership, StateFlow versus LiveData, screen-level versus local UI state, ViewModel responsibilities, DI fundamentals, package by feature and Route/Screen separation. Initially confused UDF with the repository pattern, then understood UDF as state and event flow independent of repository usage.

Practical evidence: committed GalleryViewModel and GalleryUiState; local Route/Screen integration. Revisit dependency boundaries and state ownership when storage responsibilities emerge.

## Kotlin and concurrency

Studied `MutableStateFlow.update`, compare-and-set semantics, atomic read-modify-write, lost updates, thread-safe operations versus atomic compound operations, lambda retries during concurrent updates, side effects inside update lambdas, external mutable state, AtomicInteger, object identity, structural and referential equality, mutation versus reference reassignment, and closure capture.

Reinforcement priorities:

- Distinguish successful state updates from the number of times a retryable update lambda executes.
- Explain why StateFlow atomicity does not protect independently mutable external variables.
- Trace object identity when references are reassigned and explain structural versus referential equality.
- Explain precisely what a closure captures and when a captured reference or stored value is read.

Practical evidence: side-effect-free `MutableStateFlow.update` transforms in GalleryViewModel. Revisit concurrent selection/update reasoning and operation-state updates during import; concurrent stress testing is pending.

## Compose

Studied composition and recomposition, `remember`, `rememberSaveable`, `mutableStateOf`, state hoisting, recomposition scopes, `LaunchedEffect`, `DisposableEffect`, `rememberUpdatedState`, effect keys, stale callbacks, Activity Result API, ActivityResultRegistry, registration identity across Activity recreation and lifecycle-aware collection.

Reinforcement priorities:

- Object identity across recomposition and the distinction between state object identity and its stored value.
- Closure capture and callback read timing.
- Composition lifecycle versus Android lifecycle.
- How effect keys control registration and cleanup.

Practical evidence: local GalleryRoute remembers its picker contract, registers a launcher and hoists state/events into GalleryScreen. The DisposableEffect interview question is complete; see [Interview notes](INTERVIEW_NOTES.md). Prior AndroidX internal snippets were conceptual and not verified against the exact dependency version.

## Flow and lifecycle

Studied `collectAsState`, `collectAsStateWithLifecycle`, StateFlow replay and conflation, cold versus hot Flow, upstream versus downstream, independent producer/collector lifetimes, `stateIn`, `SharingStarted.WhileSubscribed`, stop timeout, replay expiration, upstream restart, cached state retention/reset, `viewModelScope`, Main dispatcher, `Dispatchers.IO`, `delay` versus `Thread.sleep`, and main-safe suspend functions.

The developer eventually answered the three final WhileSubscribed stop timeout/replay expiration scenarios correctly after several explanations. Independent producer lifetime and upstream restart behaviour need reinforcement during actual media import, especially if UI collection stops while an operation is running. The current ViewModel uses a direct MutableStateFlow; no `stateIn`/sharing policy is implemented.

## Testing

Studied test isolation, test naming, Robolectric versus instrumentation, observable state assertions, test oracle independence, duplicate-selection edge cases, avoiding redundant assertions and unnecessary mocking/dependencies. The gallery suite contains 11 authored scenarios. See [Testing](TESTING.md) for execution results and coverage limits.

Reinforce through cancellation, storage failure, integrity and recovery tests. Record each new learning milestone with a related ticket, practical evidence, remaining gap and next reinforcement exercise.

## 2026-12-21 — VEIL-006 review continuation

Completed the mock interview (see Interview Notes) and reviewed fixes for Scaffold insets and modifier propagation, Coil video decoding, thumbnail error presentation, and generic preview accessibility. Discussed MIME type, video keyframes and scaled bitmap allocation (4K ARGB_8888 ≈ 31.64 MiB), video decoder registration and memory cache, remember dependencies and Composition lifetime versus Activity recreation, LazyColumn item disposal, and separation between thumbnail errors and media import integrity. Reinforce independent CAS reasoning and context/URI identity.

## 2026-12-27 — VEIL-006 review and validation

Completed findings #5 and #6. Extracted gallery labels and accessibility text, fixed English plurals, removed template composables and split the themed previews into isolated and full-screen variants. In the full-screen preview, Scaffold supplies padding that GalleryScreen applies through its modifier.

- **Localization:** The developer scored 9/10 on resource and pluralization questions. Reinforce the difference between choosing a plural category and formatting the count. Omitting the formatting argument leaves the placeholder visible.
- **Gradle:** Traced an unresolved Compose test dependency to a missing BOM in the instrumented test configuration. The developer restored it and the connected test passed with the project configuration.
- **Storage:** The developer observed files in Download that were missing from Photo Picker. A targeted rescan cleared the pending status for four MediaStore entries. Distinguish file presence, picker visibility and the URI access granted after selection.
- **Testing:** The developer reported manual checks passed on API 37. API 30 compatibility is deferred to VEIL-018. See [Testing](TESTING.md) for automated coverage and device evidence.

**Next session: VEIL-007 — Persistent SAF Storage Investigation.** Discuss requirements and learning objectives first. Ask the developer to propose an experiment that distinguishes file survival from permission lifetime and tests rediscovery after reinstall. Revisit CAS retries and cancellation during blocking I/O in the import phase.
