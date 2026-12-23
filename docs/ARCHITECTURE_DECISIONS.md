# PollForge - Architecture Decision Log

## Purpose

This document records significant architectural
decisions and their reasoning.

Each decision should include:

- Decision ID
- Title
- Status
- Context
- Alternatives
- Decision
- Reasoning
- Consequences

Status values: Proposed, Accepted, Superseded.
New decisions take the next free ID; IDs are never reused.

---

## ADR-001: Architectural Style

Status: Accepted

Context:
PollForge is initially being developed by one
beginner Java developer.

Alternatives:
- Layered monolith
- Modular monolith
- Microservices

Decision:
Use a modular monolith.

Reasoning:
It provides manageable complexity while maintaining
clear boundaries between business modules.

Consequences:
Modules must maintain separation of concerns.

---

## ADR-002: Package Organization

Status: Accepted

Alternatives:
- Package-by-layer (one package per technical layer)

Decision:
Use package-by-feature organization.

Reasoning:
Related components remain together, improving
maintainability as modules are introduced.

Consequences:
Module boundaries are visible in the package structure.
Modules depend on each other only through services,
and dependencies must not become circular.

---

## ADR-003: Persistence Technology

Status: Accepted

Decision:
Use Hibernate/JPA with MySQL.

Reasoning:
These are part of the developer's chosen
technology stack and learning objectives.

---

## ADR-004: Identity Model

Status: Accepted

Alternatives:
- Inheritance (Candidate extends Voter)
- Separate, duplicated Voter and Candidate records
- One table with role flags

Decision:
Use User, VoterProfile, and CandidateProfile.

Reasoning:
A person may be both a voter and a candidate.

Each registration process may have an
independent approval lifecycle.

Consequences:
Administrators are Users with the ADMIN role and no profiles.
Candidacy requires an approved voter profile (to be verified under ER-002).

---

## ADR-005: Election Model

Status: Accepted

Decision:
Represent Election and Contest separately.

Reasoning:
An election may contain multiple
constituency-specific contests.

Consequences:
A Contest is one Election in one Constituency.
Nominations, votes and results attach to a Contest.

---

## ADR-006: Version Control

Status: Accepted

Decision:
Use Git and GitHub.

Workflow:
GitHub Flow.

Practices:
- Feature branches
- Meaningful commits
- GitHub Issues
- Pull requests
- Code reviews

---

## ADR-007: Voting Privacy

Status: Accepted

Decision:
Separate voting participation records
from ballot choices.

Reasoning:
The application must prevent duplicate voting
without intentionally storing direct
voter-to-choice relationships.

Limitation:
This separation alone does not
guarantee anonymous voting.

A detailed privacy and threat-model review
will be required.

Consequences:
- Ballot records carry no timestamps or insertion-order information.
- Ballot identifiers must not reveal insertion order (exact strategy decided in Phase 6).
- Voting operations must never log a choice alongside voter identity.
- Voting-related pull requests get a "does this link a voter to a choice?" checklist item.

---

## ADR-008: Test database strategy

Status: Accepted

Context: 
concurrency and migration tests depend on real database behavior (constraints, locking, dialect), and in-memory substitutes like H2 can behave differently.

Alternatives: 
in-memory database; local MySQL test schema; Testcontainers.

Decision: 
use a separate local MySQL test schema selected by a test configuration profile; GitHub Actions provides a MySQL service for CI runs; revisit Testcontainers in Phase 12 when Docker is introduced.

Consequences: 
MySQL must run locally for integration tests; test credentials are throwaway and never real; tests must manage their own data cleanup; migrations get exercised from an empty database in CI.

---


## ADR-009: Authentication Strategy

Status: Accepted

Decision:
Introduce basic authentication and authorization
in Phase 3.

Reason:
Protect administrative and voter functionality
before implementing the voting system.

Scope:
Phase 3 introduces basic authentication (mechanism decided
in Phase 3) and CITIZEN/ADMIN authorization.

Advanced security controls (token evaluation, rate limiting,
lockout, method-level security, CORS review, secrets handling,
dependency scanning) are introduced in Phase 9.

---

## ADR-010: Continuous Integration

Status: Accepted

Decision:
Introduce basic GitHub Actions in Phase 1.

Reason:
Establish automated build and testing practices
early in development.

---

## ADR-011: Voting Concurrency

Status: Accepted

Decision:
Introduce concurrent duplicate-voting tests
alongside the initial voting implementation
in Phase 6.

Reason:
Duplicate-vote prevention is a critical
database integrity requirement.

---

## ADR-012: Voting Assurance

Status: Accepted as a project process

Decision:
Document voting-related security claims,
limitations, and threat models.

Phase 6:
Initial assurance checkpoint.

Phase 11:
Advanced assurance checkpoint.

Note:
These checkpoints are internal project
milestones, not formal security certifications.

---

## ADR-013: Database Migrations

Status: Accepted

Context:
Hibernate schema auto-generation does not reliably handle
renames, drops or data changes, and critical constraints
should be written deliberately.

Alternatives:
- Hibernate schema generation for several phases
- Flyway from the first entity

Decision:
Introduce Flyway in Phase 1. Hibernate operates in
schema validation mode only.

Consequences:
- The developer writes migrations.
- A migration merged to main is never edited; a new one is added.
- CI applies migrations to an empty MySQL database (ADR-008, ADR-010).

---

## ADR-014: DTO Usage

Status: Accepted

Decision:
Use separate request and response DTOs.
JPA entities are never returned by APIs.

Reasoning:
Prevents accidental exposure of internal fields and
decouples the API from the persistence model.

---

## ADR-015: Time Storage and Election Status

Status: Accepted

Decision:
Store and compare election instants in UTC.
Store only manually managed lifecycle states.
Derive whether voting is open from the clock and the
configured voting window.

Reasoning:
A stored status can contradict the schedule.

Consequences:
Time-sensitive tests use an injectable clock (Phase 4).

---

## ADR-016: Party Approval and Recognition

Status: Accepted

Decision:
Model party registration approval and recognition
classification as separate concepts.

Reasoning:
Approval within PollForge is not the same as official
recognition (see ER-004 and SIM-003).

---

## ADR-017: Voter Constituency Level

Status: Accepted

Context:
Assembly constituencies must fall wholly within
parliamentary constituencies (verified by ER-008).

Decision:
Store a voter's constituency at the lowest (assembly) level
and derive the parent constituency.

Consequences:
Every Assembly Constituency record needs exactly one parent Parliamentary Constituency, so a voter's Parliamentary Constituency is never stored separate UTs without a Legislative Assembly are out of scope(SIM-008). revisit if the rule changes.

---

## ADR-018: Build Tool

Status: Accepted

Decision:
Use Maven.

Reasoning:
Widely used, with a simple model for a beginner.
Exact Java and Spring Boot versions are selected in Phase 0.

---

## ADR-019: Spring Boot and Java Version

Status: Accepted

Decision:
Spring Boot version : 4.2.1
Java Version : 25

Reasoning:
Spring Boot version suggested by initializer.
Java 25 is the latest LTS

---

## ADR-020: Local development database

Status: Accepted

Alternatives:
Using root or old project's account.

Decision:
MySQL Version - 8.0.42
least privilege application user - pollforge_app rather than root.

Reasoning:
MySQL Was already installed in system with important schemas from previous projects.

Consequence:
LTS is deferred for now.

---

## ADR-021: Credential Handling

Status: Accepted

Alternatives:
Properties file

Decision:
Environmental Variables created
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD

Reasoning:
Had option of using Git-ignored local properties files but the profile had to be active everywhere and also there are leakage concerns from gitignore file.

Consequence:
ddl-auto=none until Flyway in Phase 1

---

## ADR-022: API path convention

Status: Accepted

Alternatives:
/api/v1/...

Decision:
use unversioned /api/... paths for now

Reasoning:
Because there are no external clients yet

Consequence:
revisit this before publishing the API

---

## ADR-023: LICENSE

Status: Accepted

Alternatives:
No License

Decision:
MIT License chosen

Reasoning:
It is better than no License and provides rights for commercial use.

Consequence:
The project can now be commercially used with License details.

---

## ADR-024: Geography model and data loading

Status: Accepted

Context:
PollForge needs to represent States, UTs and two levels of constituency.

Alternatives:
Separate State and UT Models
Separate Assembly and Parliamentary Constituency Models

Decision:
Single State model with State and UT types
Single Constituency Model with Assembly and Parliamentary types and optional Parent field
An AC requires a parent PC in the same State, and a PC has none
Add Goa and Delhi through a Flyway migration

Reasoning:
Both state and UT has same fields and duplication can increase rework.
Both Assembly and Parliamentary Constituencies can point to any contest and has structure according to the Architecture
A Contest (ADR-005) can point to one Constituency model, whichever its type.

Consequence:
Simpler Structure which adheres to the Documentation.
The service and database must enforce the parent rules, type and State are fixed after creation, and tests use made-up names.

---

## ADR-025: Error responses for APIs

Status: Accepted

Context: all endpoints need consistent error responses.

Alternatives:
Creating own error body for each type of error

Decision:
ProblemDetail, Spring's inbuilt model will be used

Reasoning:
ProblemDetail follows a published web standard (RFC 9457), so it's more than a Spring convention.

Consequence:
No need to  create separate bodies but still have to write central error handling that picks the status and message, and adds details about invalid fields and Spring's own implementation is there for ProblemDetail

---

## Decisions Requiring Finalization

- Authentication mechanism (HTTP Basic vs. tokens; decided in Phase 3, token evaluation in Phase 9)
- Voting transaction strategy (Phase 6)
- Document storage (Phase 10)
- Election audit strategy (Phase 11)
- Ballot identifier strategy (Phase 6)

## Decision Management

Decisions must not be silently replaced.

When a decision changes:

1. Document the reason.
2. Identify affected components.
3. Record the replacement decision.
4. Update impacted documentation.