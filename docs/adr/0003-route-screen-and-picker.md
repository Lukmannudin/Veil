# ADR-0003 — Route and Screen separation with Photo Picker

Date: 2026-12-21

Status: Accepted; working-tree implementation, final review and runtime validation pending.

Related: VEIL-006.

## Context

Gallery selection integrates system Activity Result registration, screen state collection and UI presentation. The MVP requires multi-selection for images and videos on supported Android versions.

## Decision

Use `GalleryRoute` for lifecycle-aware state collection, ViewModel coordination and Activity Result launcher. Use `GalleryScreen` for state-driven presentation and explicit user-action callbacks. Launch `PickMultipleVisualMedia` using `ImageAndVideo`; pass returned URIs to the ViewModel. Keep imported-media storage responsibilities outside selection coordination.

## Alternatives and consequences

A single composable could combine these responsibilities but increases coupling of presentation to launcher and ViewModel. A separate Route keeps Screen usable with supplied state and callbacks in previews and tests. The system Photo Picker satisfies the selection requirement with platform-mediated access; provider behaviour, URI access lifetime, fallback behaviour and video preview support need device verification.

Evidence: working-tree `GalleryRoute`, `GalleryScreen` and `MainActivity`; see [review handoff](../../ARCHITECTURE.md#veil-006-review-handoff).
