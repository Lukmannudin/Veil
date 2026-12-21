# Interview notes

## VEIL-006 — Media selection and Compose

Status: in progress, paused pending developer approval. Three main questions were planned. Historical assessments below are individual answer scores, not an overall interview score. The previous AndroidX internal snippets were conceptual and were not verified against the exact dependency version. The current catalog declares Activity Compose 1.13.0; resolved dependencies have not been verified.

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
| 2.4 `DisposableEffect` | Awaiting developer answer | Evaluate resource management, callback lifecycle and memory management. |

**Resume point — Question 2.4**

> What potential problems could occur if a composable leaves the Composition but its launcher registration remains inside ActivityResultRegistry because the onDispose cleanup operation is missing?

Wait for the developer's answer before evaluating. Keep follow-ups focused on resource management, callback lifecycle and memory management.

### Question 3 (pending)

One final main interview question remains. After completing Question 2, conduct Question 3 and conclude the VEIL-006 interview. The specific question has not been established in the supplied history. Avoid extending the interview indefinitely; capture remaining knowledge gaps for later practical reinforcement.

## Interview protocol

Conduct interviews in English, one question at a time, and wait for the answer. Follow up as needed. Evaluate technical depth, communication and engineering judgement against Junior, Mid, Senior and Staff expectations. Provide a strong example answer after evaluation. Record learning gaps and revision topics in [LEARNING_LOG.md](LEARNING_LOG.md). Do not infer an overall interview score until the interview concludes.
