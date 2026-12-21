# PollForge - System Architecture

## 1. Architecture Overview

PollForge is a Java Spring Boot backend application
designed to simulate election management and
voting processes inspired by the Indian electoral system.

## 2. Architectural Style

Architecture: Modular Monolith (ADR-001)

The application will initially consist of:

- One Spring Boot application
- One primary MySQL database
- RESTful APIs
- Feature-based package organization
- Clear separation of responsibilities

Microservices are not planned for the initial application.

## 3. Technology Stack

- Language: Java 25
- Framework: Spring Boot 4.2.1
- Persistence: Spring Data JPA / Hibernate
- Database: MySQL 8.0.42
- Build Tool: Maven
- API Style: REST
- Version Control: Git
- Repository Hosting: GitHub

## 4. Package Organization

Proposed base package:

com.<developer>.pollforge

Proposed modules:

- common 
- geography
- identity
- party
- election
- nomination
- voting
- result
- admin
- audit

These packages will be introduced incrementally.

common package exist with status sub package

## 5. Application Layers

### Controller

Responsibilities:

- Handle HTTP requests
- Accept request DTOs
- Trigger input validation
- Call service methods
- Return appropriate responses

### Service

Responsibilities:

- Implement business logic
- Enforce domain rules
- Coordinate repositories
- Manage business transactions

### Repository

Responsibilities:

- Database access
- Persistence operations
- Queries

### Entity

Responsibilities:

- Represent persistent domain data
- Define database relationships
- Support domain-specific rules

### DTO

Responsibilities:

- Define API request structures
- Define API response structures
- Prevent unnecessary exposure of entity fields

## 6. Major Domain Models

### Identity

- User
- VoterProfile
- CandidateProfile

### Geography

- State
- Constituency

### Political Parties

- Party

### Election Management

- Election
- Contest

### Nominations

- Nomination

### Voting

- VoteParticipation
- Ballot

## 7. Important Design Decisions

### User Identity

A common User entity represents an individual.

VoterProfile represents voter registration.

CandidateProfile represents candidate registration.

A person may have both profiles.

### Election and Contest

Election represents an overall electoral event.

Contest represents an election within a
particular constituency.

### Voting Privacy

Voting participation and ballot choices must
be handled separately.

Separating these records alone does not guarantee
ballot secrecy.

### Database Integrity

Critical rules must be protected through
appropriate application validations and database
constraints.

## 8. Security Considerations

- No real personal documents during development
- No credentials stored in Git
- No plaintext passwords
- Restricted administrative operations
- Voting eligibility enforcement
- Duplicate-vote prevention
- Ballot privacy
- Protected election results

## 9. Architecture Evolution

The architecture will evolve as the project grows.

Changes must be evaluated before implementation
and recorded in ARCHITECTURE_DECISIONS.md.

## 10. Architecture Status

Status: Approved baseline, synchronized with DEVELOPMENT_ROADMAP.md

Future changes must be recorded in ARCHITECTURE_DECISIONS.md
and reflected in this document.

## Development Architecture Strategy

PollForge will follow an incremental modular monolith
architecture.

### Database Management

- Phase 0: Establish MySQL connectivity.
- Phase 1: Introduce Flyway migrations.
- Hibernate will operate in schema validation mode
  after Flyway is configured.

### Authentication and Authorization

- Phase 2: Registration workflows using synthetic data.
- Phase 3: Introduce Spring Security.
- Phase 3: Implement basic authentication.
- Phase 3: Implement CITIZEN and ADMIN authorization.
- Phase 9: Introduce advanced security controls.

### Testing Strategy

- Phase 0: Has context-load test and web-slice tests for controllers. Slice test needs no database.
- Phase 1: Initial unit tests and GitHub Actions.
- Phase 3: Authentication and authorization tests.
- Phase 6: Concurrent duplicate-voting tests.
- integration and concurrency tests use a real MySQL test schema; CI uses a MySQL service; Testcontainers later (Phase 12)
- Later phases: Advanced integration,
  performance, and security testing.

### Voting Integrity

Voting participation and ballot records
will remain logically separated.

Database constraints and transactions
will protect against duplicate voting.

This design does not guarantee complete ballot anonymity.

Ballot design rules (no timestamps or ordering information,
non-sequential identifiers, no logging of a choice alongside
voter identity) are defined in ADR-007.
Assurance levels are defined in ASSURANCE.md.

Security limitations will be documented
and reviewed throughout development.