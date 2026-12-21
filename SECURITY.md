# Security and data integrity

## VEIL-002 threat model (draft)

Status: historically discussed; documented on 2026-12-21 for developer review and final approval. The following constraints are agreed MVP requirements. Provider behaviour, recovery feasibility and mitigations requiring implementation remain unverified.

Veil's MVP addresses accidental exposure and prevention of media loss. Unencrypted media may be accessible to people or software with access to its storage. Encryption, PIN, biometric authentication and cloud backup are deferred. Strong confidentiality against file managers, privileged software or device compromise is outside the MVP security guarantees.

Assets include original and hidden photo/video bytes, restored copies, thumbnails, temporary files, metadata and operation records. Trust boundaries include the application, Android media and document providers, user-selected storage, system backup and other apps with access to shared storage.

| Risk | Intended mitigation / validation |
|---|---|
| Unencrypted media exposure and file manager access | Communicate storage visibility and MVP limitations; investigate actual provider visibility. |
| Thumbnail/cache leakage | Evaluate Coil and platform thumbnail caching; decide appropriate cache and retention policies. |
| Sensitive logs and metadata | Minimise private URI, filename, content and location data in logs and operation records. |
| Application backup/device transfer | Inspect backup rules, identify sensitive state, validate exclusions and behaviour on supported OS versions. |
| Storage exhaustion, partial writes, provider errors | Stream bounded buffers; handle write/close failures; keep source until recoverable destination is verified. |
| Permission revocation or provider unavailability | Handle denied or lost access, allow reselection where appropriate, keep recoverable copies. |
| Cancellation, process death and interrupted imports | Make cleanup/recovery explicit, persist operation progress when required, reconcile incomplete files without deleting the last good copy. |
| Interrupted restoration | Verify and finalise restored copy before removing hidden media; reconcile retries. |
| Uninstall and reinstall | Validate selected storage survival, ability to reacquire access and discover valid media without relying on app-private state. |
| Original deletion denied or fails | Preserve both copies; record outcome and support safe retry with explicit consent. |

## Data integrity requirements

Intended import workflow (planned):

1. Copy the source non-destructively to the selected destination using bounded streaming.
2. Verify integrity and recoverability of the destination, including successful completion and readability. Choose the verification method in VEIL-010.
3. Finalise the destination using provider-supported operations; track partial or invalid copies for safe recovery.
4. Record the operation durably and reconcile records with actual stored files (VEIL-015/016).
5. Request explicit user consent before deleting the original (VEIL-011, following compatibility investigation VEIL-017). Preserve both copies on denial or failure.

Intended restoration workflow (planned): copy → verify → finalise restored destination → remove hidden copy. Retain the hidden copy whenever restoration cannot be verified or finalised.

Always prioritise integrity and recovery over duplicate avoidance. Avoid inventing cryptographic algorithms. SAF operations must be evaluated for actual provider capabilities; do not rely on atomic rename or transactional filesystem semantics. If Room is introduced later, its database transactions cannot by themselves make independent filesystem operations atomic. Design for interruption between steps and safe reconciliation on restart. Foreground sequential import is the initial approach; uninterrupted background execution is outside scope.

## SAF investigation gate (VEIL-007)

Before choosing a persistent storage design, test user-selected directory accessibility, persisted permissions across restart, behaviour after uninstall/reinstall and reselection, media discovery, provider-specific create/write/read/rename/delete behaviour, partial writes, storage exhaustion and permission revocation. Determine whether recoverability can meet the approved MVP goal and document constraints or required product decisions before destructive operations. No storage or deletion implementation exists in the inspected source.

## Current code observations

- [GalleryRoute](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryRoute.kt) obtains picker URIs; no persistent URI access or durable file handling is implemented.
- [GalleryScreen](app/src/main/java/com/lukmannudin/veil/feature/gallery/GalleryScreen.kt#L139) loads selected URIs through Coil without an explicit cache policy at the call site. Actual cache behaviour is unknown. Review before handling hidden media.
- [AndroidManifest.xml](app/src/main/AndroidManifest.xml#L5) has `allowBackup="true"`. [backup_rules.xml](app/src/main/res/xml/backup_rules.xml) and [data_extraction_rules.xml](app/src/main/res/xml/data_extraction_rules.xml) contain template rules without active sensitive-data exclusions. This is an open backup-policy decision; no current sensitive persisted media implementation was found. Validate backup and device-transfer behaviour before storing sensitive durable state.

These findings are source-based. Security mitigations and provider behaviour have not been tested during documentation initialisation.

## Future encryption and authentication

Defer design until the MVP storage and recovery constraints are validated. Future key management must explicitly resolve the conflict between Android Keystore key removal on uninstall and recovering encrypted media after reinstall. Threat model, key recovery requirements and authentication design require separate approval before implementation.
