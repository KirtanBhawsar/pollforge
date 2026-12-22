# PollForge - Development Roadmap

**Status:** Approved planning baseline, based on the revised Claude roadmap supplied by the developer  
**Current stage:** Phase 1 Geography, persistence foundations and first CI   
**Approach:** Backend first; modular monolith; Java, Spring Boot, Spring Data JPA/Hibernate, MySQL, Maven; Git/GitHub from Day 1  
**Who writes the code:** The developer. Claude provides architectural guidance, task planning and review, not unsolicited implementation code.

## 1. Vision and scope

Build PollForge incrementally as an **educational election-management and online-voting simulation inspired by Indian electoral processes**. The initial deliverable is a working backend, tested through REST APIs, with a clear path toward more advanced engineering practices.

**Not a certified or government-authorized election platform.** Never use real identity documents, real voter records, or genuine votes during development. A working demo does not establish end-to-end election security, privacy, or regulatory compliance.

## 2. Standing architectural principles

- Start with a single modular Spring Boot application and one MySQL database; organize packages by business feature.
- Preserve the distinction between `User`, `VoterProfile` and `CandidateProfile`.
- Preserve the distinction between `Election` and constituency-specific `Contest`.
- Use request/response DTOs rather than exposing JPA entities through APIs.
- Enforce business invariants in services and durable integrity constraints in the database.
- Keep party registration approval distinct from party recognition classification.
- Store/compare election instants consistently in UTC; determine voting-window openness from the clock and relevant lifecycle state.
- Keep voter participation separate from ballot selections. This structure reduces direct linkage but **does not guarantee anonymity**.
- Use GitHub Flow: small feature branches, meaningful commits, reviews and pull requests.
- Introduce new tools as needed; do not pre-build unneeded modules.

## 3. Finalized phase sequence

### Phase 0 - Foundations
**Status:** Completed 
**Objective:** Establish a reproducible backend project and repository.

**Work:**
- Verify JDK, IDE, Git, GitHub account, API client and MySQL prerequisites.
- Create the GitHub repository, README and appropriate `.gitignore`.
- Generate a minimal Spring Boot/Maven project; connect to MySQL using non-committed credentials and a dedicated local database user.
- Add a simple health-style endpoint and verify the application starts.
- prepared documentation set is committed into docs/ (they already exist as drafts).
- Label the project clearly as an educational simulation in the README.

**Learn:** IDE and terminal basics, Java/JDK vs. Maven, Spring Boot startup, externalized configuration, Git add/commit/push, README conventions.

**Evidence of completion:** Application can be cloned and started following instructions; endpoint responds; no secrets or real personal data are committed; initial documentation exists.

**Suggested work items:** 0.1 environment and repository; 0.2 project skeleton; 0.3 MySQL setup; 0.4 safe database configuration; 0.5 endpoint and smoke test; 0.6 documentation and initial milestone.

### Phase 1 - Geography, persistence foundations and first CI
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** A complete State/Constituency REST API vertical slice.

**Work:**
- State and Constituency models and relationships.
- Request/response DTOs, validations, consistent HTTP errors and centralized exception handling.
- Introduce **Flyway** database migrations and set Hibernate schema handling to **validate**, not automatic schema creation/update.
- Add initial unit tests and a minimal GitHub Actions workflow that builds and tests the application.
- CI workflow runs against a MySQL service so migrations are applied to an empty database.

**Learn:** Spring MVC layering, JPA relationships, repository/service boundaries, Bean Validation, schema migration basics, basic CI.

**Evidence of completion:** Valid CRUD operations work; invalid/duplicate requests receive controlled errors; migration from a clean database succeeds; tests pass locally and through CI.

**Verification point:** Confirm the constituency hierarchy against official sources before treating it as a faithful representation of Indian election geography.

### Phase 2 - Users and voter registration
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Manage voter onboarding and administrator review.

**Work:**
- `User` and `VoterProfile` with independent lifecycle states.
- Registration, pending review, approval and rejection with a recorded reason.
- Minimum-age rule tied to the electoral rules register (with source/verification status).
- Tests for allowed and disallowed transitions.
- ER-001 must be verified from a primary source before the minimum-age rule is implemented.

**Learn:** one-to-one relations, enums persisted as strings, state transitions, transactions, testing business rules.

**Known temporary limitation:** Admin endpoints are not yet protected until Phase 3. Use only local/synthetic data and do not expose this phase publicly.

**Evidence of completion:** Registration and review workflows pass validations and transition tests; temporary access-control gap is documented.

### Phase 3 - Basic authentication and authorization
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Replace the temporary unprotected workflows with authenticated, role-appropriate access.

**Work:**
- Add credential storage via a **new Flyway migration**, with correctly hashed passwords.
- Implement simple login and current-user resolution.
- Implement `CITIZEN` and `ADMIN` authorization rules.
- Protect existing registration-review and other restricted endpoints.
- Deny normal voter access unless the relevant profile is approved.
- Add authenticated access/denial tests.

**Learn:** Spring Security fundamentals, authentication vs. authorization, credential handling and role-based rules.

**Evidence of completion:** Unauthorized operations are rejected; approved user and administrator permissions work as intended; credentials are not logged or committed.

### Phase 4 - Elections and Contests
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Represent elections with constituency-specific contests and voting schedules.

**Work:** Election, Contest, election type, status and timing rules; create/manage contests; validate geography against election type; use injectable clock for time-sensitive tests.

**Learn:** temporal modeling, UTC instants, derived vs. stored status, lifecycle invariants, cross-field validation.

**Evidence of completion:** Correct contest creation and election-open/closed determination, including boundary-time tests.

### Phase 5 - Parties, candidates and nominations
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Produce valid candidate lists for contests.

**Work:** Party application and approval; separate recognition classification; candidate approval; nominations for approved-party candidates or independents; nomination acceptance/rejection and eligibility rules.

**Learn:** cross-module workflows, optional relationships, domain constraints and duplicate prevention.

**Evidence of completion:** Each contest exposes only accepted nominations; invalid affiliation, status and repeated nominations are rejected and tested.

**Verification point:** Real-world nomination, party recognition and candidate-eligibility rules remain distinct from prototype simplifications.

### Phase 6 - Voting and initial assurance
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Implement a synthetic-data voting prototype with basic integrity controls and explicit limitations.

**Work:**
- Contest-specific eligibility and ballot retrieval.
- Separate `VoteParticipation` and `Ballot` records without an intentional direct voter-to-selection relationship.
- Transactional vote recording; database uniqueness for one participation per voter per contest.
- Test **concurrent duplicate-vote attempts now**, not only later.
- Create **threat model v1**, an **assurance Level 1** checklist, and a **claims/non-claims** table defining what has and has not been demonstrated.
- concurrency test runs against the real MySQL test schema (ADR - 008).
- no ballot timestamps or ordering information, identifiers that don't reveal insertion order, no choice-plus-identity logging
- voting pull-request checklist item.

**Learn:** transaction atomicity, uniqueness under races, threat modeling, limitations of simplistic ballot unlinkability.

**Evidence of completion:** Invalid voter/contest/nomination cases fail; racing submissions cannot produce more than one counted vote; no endpoint intentionally reveals a voter-to-choice link; assurance limitations are recorded; inspecting stored data and logs shows no voter-to-choice link and no timing or ordering correlation.

**Important:** “Assurance Level 1” is a working project checkpoint label, **not an established certification**. Its exact criteria must be explicitly written and approved before claiming it is met.

### Phase 7 - Results and publication
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Objective:** Publish aggregate results to the public under controlled lifecycle rules.

**Work:** Contest-level aggregation, election results, winning-candidate calculation, ties/exception handling, publication gate, public read-only APIs.

**Learn:** aggregation queries, result DTOs, publication workflows and information leakage prevention.

**Evidence of completion:** Aggregate results are hidden before authorized publication; public endpoints show only permitted result information; end-to-end synthetic election demo executes.

**Milestone:** Educational MVP complete; not a real-election-ready system.

### Phase 8 - Quality hardening
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Work:** API pagination, API documentation, responsible logging, review of test coverage and CI-gated branch protection.

**Learn:** API maintainability, diagnostics, coverage interpretation and pull request quality gates.

**Evidence of completion:** Documented APIs, meaningful test checks and enforced repository quality controls as supported by the repository settings.

### Phase 9 - Security hardening
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Work:** Evaluate token-based authentication, add appropriate rate limiting and lockout, method-level security, CORS review, improved secrets handling and dependency scanning.

**Learn:** threat-based security controls and session/token tradeoffs.

**Evidence of completion:** Security controls are documented and verified with negative-path tests; remaining security gaps are explicitly tracked.

### Phase 10 - Documents and photos
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Work:** Synthetic document workflows, safe upload handling, type/size validation, protected retrieval, storage decisions, retention/deletion and encryption review.

**Learn:** untrusted file handling and sensitive data lifecycle management.

**Evidence of completion:** Unauthorized file access and malformed inputs are rejected; no real identity documents are used in development.

### Phase 11 - Audit, advanced concurrency and privacy review
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Work:** Administrator audit trail, locking and state-change races, vote/participation correlation analysis, validation of **assurance Level 2** criteria.

**Learn:** advanced transactions, timing risks, audit integrity, privacy threat modeling.

**Evidence of completion:** Risk-focused tests and reviews completed; limitations and unresolved threats documented.

**Important:** “Assurance Level 2” is a project-internal checkpoint, not a government or independent certification.

### Phase 12 - Production readiness engineering
**Status:** [Refer PROJECT_PROGRESS file to see status](PROJECT_PROGRESS.md)  
**Work:** Docker, local test schema, controlled continuous delivery, monitoring, performance testing and tuning, caching only when justified, deployment and operational documentation.

**Learn:** reliable builds, environment separation, observability, performance and incident readiness.

**Evidence of completion:** A reproducible deployment demonstration with documented operational controls and limitations. This **does not** establish authorization or suitability to conduct actual elections.

## 4. Per-task workflow

1. Create or refine a GitHub Issue with scope and acceptance criteria.
2. Learn the required concepts and choose the smallest appropriate design.
3. Create a feature branch when appropriate.
4. Implement code personally, using synthetic data.
5. Run relevant tests and review failures.
6. Ask Claude for a code/design review without automatic rewrite.
7. Commit coherent changes, open a pull request, self-review and merge after checks pass.
8. Update the documents as per the update policy in PROJECT PROGRESS file. [Refer PROJECT_PROGRESS file to see update policy](PROJECT_PROGRESS.md)
9. Mark the task done only after verification; tag meaningful milestones when appropriate.

## 5. Documentation and source of truth

- `docs/PROJECT_REQUIREMENTS.md`: What the system must do.
- `docs/ARCHITECTURE.md`: Current implemented and approved structure.
- `docs/DEVELOPMENT_ROADMAP.md`: Approved sequence and phase-level acceptance criteria.
- `docs/ARCHITECTURE_DECISIONS.md`: Decisions and their status.
- `docs/PROJECT_PROGRESS.md`: Verified completion status.
- `docs/ELECTORAL_RULES.md`: Legal/electoral claims, official sources and verification status.
- `docs/SIMPLIFICATIONS.md`: Intentional departures from Indian electoral processes.
- `docs/ASSURANCE.md`: Threat model version, levels/checkpoint definitions, claims and non-claims, evidence and gaps.

The documents above should be kept version-controlled in GitHub. Upload/update the current approved copies in Claude Project Knowledge after significant revisions; do not keep conflicting versions as equally authoritative.

## 6. Open planning items (not permission to block Phase 0)

- Confirm exact JDK/Spring Boot versions and development tooling during Phase 0.
- Define the precise meaning and acceptance criteria for project-internal assurance Levels 1 and 2.
- Confirm election geography, registration eligibility, nomination rules and result rules against official electoral sources as modules are introduced.
- Choose an appropriate authentication mechanism in Phase 3; evaluate token-based alternatives in Phase 9.
- Make threat-model and privacy limitations explicit before describing the MVP as “secret” or “secure.”

## 7. Immediate next step

**Start Phase 1, Task 1.1:** 
