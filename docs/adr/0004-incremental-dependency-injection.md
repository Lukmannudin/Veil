# ADR-0004 — Incremental architecture and manual dependency injection

Date: 2026-12-21

Status: Accepted direction; dependency injection infrastructure deferred until justified.

Related: VEIL-005, future import and persistence tickets.

## Context

Current gallery selection has no external ViewModel dependencies. Future storage workflows will likely require independently testable responsibilities.

## Decision

Prefer constructor injection and manual dependency wiring initially. Introduce repositories and use cases when they have a concrete role in data access, orchestration or reuse. Evaluate Hilt, Room and additional Clean Architecture layers against actual requirements before adoption.

## Alternatives and consequences

Dependency injection frameworks and additional layers can help larger dependency graphs and complex boundaries. They impose configuration and abstraction overhead. Manual wiring is straightforward for a small graph but requires revisiting scoping and construction as responsibilities expand. Persistence needs will be evaluated separately in VEIL-015.

Evidence: GalleryViewModel has no constructor dependencies and `GalleryRoute` uses default `viewModel()` creation; no DI infrastructure, repository or use case exists in inspected application source.
