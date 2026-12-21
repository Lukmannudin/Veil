# Architecture decision records

Initial records dated 2026-12-21 capture established project decisions and outstanding design questions. Accepted denotes decisions agreed in the supplied project context; implementation status is separately indicated. Proposed decisions require investigation and approval. Deferred decisions await concrete requirements.

| Record | Decision | Status |
|---|---|---|
| [ADR-0001](0001-single-module-feature-packages.md) | Single application module and feature packages | Accepted, implemented |
| [ADR-0002](0002-gallery-state-and-udf.md) | MVVM, UDF and StateFlow | Accepted, state management committed; UI integration local |
| [ADR-0003](0003-route-screen-and-picker.md) | Route/Screen responsibilities and Photo Picker | Accepted, implemented locally; review pending |
| [ADR-0004](0004-incremental-dependency-injection.md) | Incremental architecture and manual DI | Accepted direction, injection deferred until needed |
| [ADR-0005](0005-storage-and-recovery.md) | Non-destructive import and persistent storage investigation | Integrity constraints accepted; SAF design proposed/unverified |

Record new decisions with context, considered alternatives, decision status, consequences and links to related tickets. Supersede earlier records explicitly when the direction changes.
