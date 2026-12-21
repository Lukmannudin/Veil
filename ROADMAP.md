# Roadmap

Baseline: 2026-12-21. Statuses preserve the supplied historical roadmap, with local implementation evidence recorded alongside them. Execution order is intentional and prioritises recoverability before destructive operations.

| Order | Ticket | Description | Status / completion gate |
|---:|---|---|---|
| 1 | VEIL-001 | Define MVP requirements | Approved |
| 2 | VEIL-002 | Define threat model | Discussed; draft documented in [SECURITY.md](SECURITY.md); final approval pending |
| 3 | VEIL-003 | Initialise Android project | Completed; `4b729bd` |
| 4 | VEIL-004 | Configure Gradle and version catalog | Completed historically; subsequent local changes require validation |
| 5 | VEIL-005 | Establish architecture and state management | Implementation completed; `8344c5d`; documentation initialised, review/approval pending |
| 6 | VEIL-006 | Implement media selection using Photo Picker | Implementation checkpoint; interview completed; review findings 1–4 resolved or scoped; resume at finding 5; runtime validation pending |
| 7 | VEIL-007 | Investigate persistent SAF storage feasibility | Not started; validate persistence, provider capabilities and reinstall recovery |
| 8 | VEIL-008 | Implement non-destructive media import | Not started; preserve source, stream data, handle partial results |
| 9 | VEIL-009 | Implement import progress and cancellation | Not started; foreground progress, cooperative cancellation and cleanup |
| 10 | VEIL-010 | Implement media integrity verification | Not started; define verification evidence and reject invalid copies |
| 11 | VEIL-015 | Implement persistent operation state | Not started; durable operation records and explicit state transitions |
| 12 | VEIL-016 | Recover interrupted operations | Not started; reconcile persisted records with destination contents and enable safe retries |
| 13 | VEIL-012 | Display imported media gallery | Not started; flat gallery of validated imported files |
| 14 | VEIL-013 | Implement media restoration | Not started; copy, verify and finalise before removing hidden copy |
| 15 | VEIL-014 | Implement reinstall recovery | Not started; rediscover recoverable media after reselecting storage |
| 16 | VEIL-017 | Investigate original media deletion compatibility | Not started; evaluate URI types, provider permissions, OS versions and consent |
| 17 | VEIL-011 | Implement original media deletion with explicit consent | Not started; verified recoverable copy, operation history and consent required |
| 18 | VEIL-018 | Perform final MVP validation | Not started; validate product scope, failure recovery and end-to-end integrity |

## Current integration and completion gates

- Review this documentation and approve the draft threat model separately (VEIL-002).
- Review VEIL-005 architecture documentation against the committed implementation.
- Complete VEIL-006 code review, address confirmed issues and validate the current dependency configuration, build, unit tests and device behaviour. See [Architecture](ARCHITECTURE.md#veil-006-review-handoff) and [Testing](TESTING.md).
- VEIL-006 interview completed. See [Interview notes](INTERVIEW_NOTES.md). Resume the remaining code review at Finding #5 (string resources and plurals).
- Developer authorised a progress checkpoint commit and push. Finish review and runtime validation before closing VEIL-006 and discussing VEIL-007 requirements.

## Ticket workflow

Before starting each implementation ticket, clarify the objective and learning goals, discuss alternatives and trade-offs, and define scope, product and technical acceptance criteria, edge cases, tests, definition of done and related interview topics. The developer proposes a solution before guided implementation. Review code and tests, update documentation with permission, conduct the relevant interview and record remaining learning gaps. Keep individual tickets independently testable.
