# PollForge - Prototype Simplifications

## Purpose

Document deliberate differences between
PollForge and actual Indian electoral processes.

PollForge is an educational simulation.

## Current Simplifications

### SIM-001: Online Voting

PollForge uses REST APIs to simulate voting.

This is not equivalent to the physical
electoral infrastructure used in Indian elections.

Related electoral rule(s): ER-006, ER-003

### SIM-002: Registration Verification

Voter and candidate registration will initially
use simplified administrative approval workflows.

Related electoral rule(s): ER-001, ER-002

### SIM-003: Political Party Registration

Party registration will initially use
a simplified verification workflow.

Party recognition remains a separate concept.

Related electoral rule(s): ER-004

### SIM-004: Candidate Nominations

Initial nominations use a simplified
submission and approval process.

More detailed electoral procedures
may be introduced later.

Related electoral rule(s): ER-005

### SIM-005: Election Scheduling

Initially, elections will use defined
start and end timestamps.

More complex polling schedules are deferred.

Related electoral rule(s): none yet

### SIM-006: Administrative Structure

Initially, election administration
will use a simplified ADMIN role.

Additional official responsibilities
may be modeled in later phases.

Approvals are handled through generic
administrator workflows.

Related electoral rule(s): none yet

### SIM-007: Result Declaration

Results are published through an authorized administrator
action. This is not equivalent to counting and declaration
under the real electoral process.

Real process details: to be documented after ER-007 is verified.

Related electoral rule(s): ER-007

Status: Planned (Phase 7)

## Recording New Simplifications

Each new simplification should identify:

- Simplification ID
- Description
- Reason
- Difference from verified electoral rules
- Related electoral rule(s) (ER IDs)
- Affected modules
- Future enhancement considerations
- Status