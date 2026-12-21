# Interview notes

## VEIL-006 — Media selection and Compose

Status: completed on 2026-12-21. Three main questions were planned. Historical assessments below are individual answer scores, not an overall interview score. The previous AndroidX internal snippets were conceptual and were not verified against the exact dependency version. The current catalog declares Activity Compose 1.13.0; resolved dependencies have not been verified.

### Question 1 — Lifecycle-aware Flow collection (completed)

Topics included `collectAsStateWithLifecycle`, upstream collection, StateFlow caching, `WhileSubscribed`, stop timeout and replay expiration. The developer improved after explanations.

| Answer | Historical assessment |
|---|---|
| Initial lifecycle-aware collection | 7.25/10 |
| WhileSubscribed timeline follow-up | 6.5/10 |
| Final stop timeout and replay expiration scenario | All three answers correct |

Revisit independent producer and collector lifetimes and upstream restart behaviour during media import implementation.

### Question 2 — Activity Result API and Compose (in progress)

| Sub-question | Assessment | Observed understanding / gap |
|---|---|---|
| 2.1 `remember` | 7/10 | Understood object recreation and unchanged effect keys. Initially misidentified failure as incorrect callback routing; potentially accessing an uninitialised holder was the missing explanation. |
| 2.2 `rememberSaveable` | 7.5/10 | Understood configuration changes and potential result-delivery failure; registration identity needed a more precise explanation. |
| 2.3 `rememberUpdatedState` | 5/10 | Identified the latest callback; needs reinforcement on state object identity, stored callback reference, closure capture and read timing. |
| 2.4 `DisposableEffect` | 7/10 | Identified memory retention and duplicate registrations; reinforced in-flight result delivery to obsolete callbacks and independent launcher operation lifetime. |

**Historical question — Question 2.4**

> What potential problems could occur if a composable leaves the Composition but its launcher registration remains inside ActivityResultRegistry because the onDispose cleanup operation is missing?

This question has been answered and evaluated as recorded above.

### Question 3 — Atomic StateFlow updates (completed)

Assessment: 6.5/10. Initially reasoned about a queue and misunderstood failed CAS. After guided tracing, correctly explained that the transform may execute twice for one successful update and moved analytics outside the retryable lambda. Reinforce CAS reasoning, atomicity boundaries, and the distinction between a request event and a completed or effective state change.

The three planned interview questions are complete. Continue the remaining code review and practical validation.

## Interview protocol

Conduct interviews in English, one question at a time, and wait for the answer. Follow up as needed. Evaluate technical depth, communication and engineering judgement against Junior, Mid, Senior and Staff expectations. Provide a strong example answer after evaluation. Record learning gaps and revision topics in [LEARNING_LOG.md](LEARNING_LOG.md). Do not infer an overall interview score until the interview concludes.
