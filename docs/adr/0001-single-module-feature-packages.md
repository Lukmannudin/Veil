# ADR-0001 — Single application module and feature packages

Date: 2026-12-21

Status: Accepted; implemented.

Related: VEIL-003, VEIL-005.

## Context

Veil is an early-stage Android learning and portfolio project. Its current functionality is concentrated in gallery selection.

## Decision

Use one `:app` module and organise application code by feature. Keep shared UI/theme responsibilities in their own package. Defer additional Gradle modules until build, ownership, isolation or reuse requirements justify them.

## Alternatives and consequences

Layer-based packages and multi-module architecture can enforce boundaries when responsibilities grow, at the cost of more navigation, configuration and dependency management. Feature packages keep related responsibilities together while the project remains small. Package boundaries require engineering discipline and can later inform module extraction.

Evidence: `settings.gradle.kts` includes only `:app`; `feature/gallery` and `ui/theme` exist. See [Architecture](../../ARCHITECTURE.md).
