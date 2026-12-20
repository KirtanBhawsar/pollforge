# PollForge - Security and Election Assurance

## Purpose

Track security assumptions, limitations,
risk assessments, and evidence collected
during development.

## Important Disclaimer

PollForge is an educational election
management and voting simulation.

It is not certified or authorized
to conduct government elections.

## Assurance Checkpoints

### Level 1 - Initial Voting Integrity Review
structural prototype. Participation and ballots are separated, no direct link, no choice exposed through APIs or logs.

Planned for Phase 6.

Proposed review areas:

- Voting eligibility
- Duplicate-vote prevention
- Transaction consistency
- Concurrent voting behavior
- Separation of participation and ballot records
- Basic threat modeling
- Security claims and limitations
- ballot record design (no timestamps or ordering information; identifiers that don't reveal order)
- logging hygiene for voting operations

Status: Not Started

Final acceptance criteria:
To be defined before Phase 6.

### Level 2 - Advanced Integrity and Privacy Review
hardened prototype. Threat-model-driven hardening, correlation analysis, audit, and tested security controls.

Planned for Phase 11.

Proposed review areas:

- Administrative auditing
- Advanced concurrency
- Election state-change races
- Data correlation risks
- Privacy limitations
- Security control effectiveness
- database account privilege separation
- effectiveness of Phase 9 security controls
- administrator audit coverage

Status: Not Started

Final acceptance criteria:
To be defined before Phase 11.

### Level 3 - Independent Review (out of scope)

An independently reviewed level, covering external security,
legal, accessibility and operational assessment, is outside
the scope of PollForge. PollForge will not claim this level.

## Threat Model

Version: Not Started

### Assets

To be identified.

### Threat Actors

To be identified.

### Trust Boundaries

To be identified.

### Security Risks

To be documented.

### Mitigations

To be documented.

### Remaining Risks

To be documented.

## Claims and Non-Claims

### Claims

Only verified properties supported
by testing or review evidence
may be recorded here.

### Non-Claims

PollForge does not currently claim:

- Government authorization
- Certified election security
- Complete ballot anonymity
- Resistance to every form of election fraud
- Production readiness
- protection against actors with full database or server access (administrators, database operators, infrastructure operators)
- resistance to coercion or vote buying
- end-to-end or voter verifiability
- independent security, legal, accessibility or operational assessment

## Review History

No assurance reviews completed.