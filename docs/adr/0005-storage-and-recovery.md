# ADR-0005 — Non-destructive import and persistent storage investigation

Date: 2026-12-21

Status: Accepted data-integrity constraints and foreground import approach; proposed SAF storage design pending feasibility and threat-model approval.

Related: VEIL-002, VEIL-007 through VEIL-010, VEIL-015/016, VEIL-013/014, VEIL-017/011.

## Context

The MVP aims to preserve recoverability after uninstall and reinstall, while using unencrypted media and prioritising prevention of data loss. Storage provider operations may fail or be interrupted. Persistence and actual provider capabilities have not been validated.

## Decision

Investigate user-selected persistent storage through SAF before selecting a storage design. Use sequential foreground import initially. Copy, verify integrity and recoverability, finalise the destination and record the operation before requesting explicit consent for original deletion. Retain both copies if deletion is denied. For restoration, copy, verify and finalise before removing the hidden copy. Discard or safely recover incomplete imports. Durable operation state and recovery must precede destructive media operations in the roadmap.

## Alternatives and consequences

App-private storage and user-selected shared/document-provider storage must be evaluated against uninstall survival, access, visibility and recovery goals. SAF cannot be assumed to supply atomic rename or transactional operations. Foreground sequencing simplifies initial orchestration but offers limited execution continuity; persistent recovery remains necessary. Duplicate copies may remain intentionally to protect recoverability.

VEIL-007 must establish storage feasibility. The verification mechanism, operation records, provider-specific finalisation and deletion compatibility are later decisions. See [Security](../../SECURITY.md) for the draft threat model and [Roadmap](../../ROADMAP.md) for order.
