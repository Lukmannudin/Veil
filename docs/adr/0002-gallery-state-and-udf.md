# ADR-0002 — MVVM, unidirectional data flow and StateFlow

Date: 2026-12-21

Status: Accepted; state management committed, UI integration in working tree.

Related: VEIL-005, VEIL-006.

## Context

The gallery needs a predictable screen-level selection state, incremental events and testable state updates across configuration changes.

## Decision

Use MVVM and unidirectional data flow. The ViewModel owns a `MutableStateFlow<GalleryUiState>` and exposes a read-only `StateFlow`. UI events request updates; transforms use `update` and remain side-effect-free. Collect screen state with lifecycle awareness in Compose. Keep local UI state close to its owner where appropriate. URI equality prevents duplicate selections; content integrity is a separate responsibility.

## Alternatives and consequences

Local Compose state is appropriate for transient presentation concerns. LiveData is another observable state option. StateFlow fits Kotlin coroutine-based state handling and supports current-state reads in tests. Atomic state updates require retry-safe transforms and do not coordinate unrelated mutable state. A ViewModel is insufficient for durable operation recovery; persistent state will be designed in later tickets.

Evidence: committed GalleryViewModel, GalleryUiState and 11 authored tests (`8344c5d`); local `GalleryRoute.collectAsStateWithLifecycle()`. See [Architecture](../../ARCHITECTURE.md) and [Testing](../../TESTING.md).
