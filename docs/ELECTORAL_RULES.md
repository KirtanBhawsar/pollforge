# PollForge - Electoral Rules Reference

## Purpose

Document verified Indian electoral rules
and distinguish them from PollForge-specific
simulation requirements.

## Authoritative References

Primary references:

- Election Commission of India
  https://www.eci.gov.in

- Representation of the People Act, 1950

- Representation of the People Act, 1951

- Applicable electoral rules and official guidelines

## Verification Policy

Every real-world electoral rule must include:

1. Rule description
2. Official source
3. Legal or regulatory reference, if applicable
4. Date the source was accessed
5. Verification status
6. PollForge implementation decision

A rule is marked Verified only after the developer has read
a primary source. Rules are verified when the phase that
implements them is planned, not all at once.

Do not treat unverified assumptions
as established electoral requirements.

---

## Rule ER-001: Voter Eligibility

Topic:
Minimum voting age.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Verification required.

PollForge Proposal:
Validate voter age during registration.

Needed by:
Phase 2

Related simplification:
SIM-002

Implementation:
Not started.

---

## Rule ER-002: Candidate Eligibility

Topic:
Candidate eligibility requirements.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Verification required.

PollForge Proposal:
Introduce eligibility validation
during candidate registration.

Needed by:
Phase 5

Related simplification:
SIM-002

Implementation:
Not started.

---

## Rule ER-003: Constituency-Based Voting

Topic:
Voter assignment to constituencies.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Detailed verification required.

PollForge Proposal:
Restrict each voter to the appropriate
constituency-specific contest.

Needed by:
Phase 1 (hierarchy) and Phase 4

Related simplification:
SIM-001

Implementation:
Not started.

---

## Rule ER-004: Political Parties

Topic:
Party registration and recognition.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Detailed verification required.

PollForge Proposal:
Separate party registration approval
from national/state recognition.

Needed by:
Phase 5

Related simplification:
SIM-003

Implementation:
Not started.

---

## Rule ER-005: Candidate Nominations

Topic:
Nomination and scrutiny procedures.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Detailed verification required.

PollForge Proposal:
Start with a simplified nomination
approval workflow.

Needed by:
Phase 5

Related simplification:
SIM-004

Implementation:
Not started.

---

## Rule ER-006: Ballot Secrecy

Topic:
Secrecy of voting.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Detailed verification required.

PollForge Proposal:
Keep voting participation and
ballot choices separate.

Needed by:
Phase 6

Related simplification:
SIM-001

Implementation:
Not started.

---

## Rule ER-007: Election Results

Topic:
Vote counting and result declaration.

Real-world rule:
Not yet documented.

Official source:
Not yet verified.

Legal reference:
Not yet verified.

Date accessed:
Not yet verified.

Status:
Detailed verification required.

PollForge Proposal:
Publish results after an
authorized administrative action.

Needed by:
Phase 7

Related simplification:
SIM-007

Implementation:
Not started.

---

## Prototype Simplifications

PollForge-specific simplifications are recorded in
SIMPLIFICATIONS.md and must not be represented
as exact implementations of Indian electoral law.

## Future Enhancements

Potential enhancements:

- NOTA
- Nomination withdrawal
- Election phases
- By-elections
- Detailed administrative roles
- Electoral roll management
- Advanced result declaration workflows

All enhancements must be validated
before implementation.