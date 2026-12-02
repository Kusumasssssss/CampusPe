# CampusPe Website Test Plan

## 1. Objective

Evaluate the CampusPe pre-production website independently, record reproducible findings, and assess user-facing behavior using safe synthetic inputs.

## 2. System under test

- URL: `https://preprod-5927.campuspe.com/`
- Type: pre-production website
- Browser/OS: Chrome on Windows (environment dependent)
- Automation: Java 17+, Selenium WebDriver 4, JUnit 5, Maven
- Data: synthetic only; no actual job applications or real user accounts

## 3. Scope

In scope: homepage availability, sign-in entry and form visibility, empty and malformed credential validation, rejection of a synthetic unknown user, sign-up entry visibility, navigation and visible content. Manual exploratory review includes the homepage cards visible in the supplied screenshots.

Out of scope until access/instructions are supplied: successful authentication, registration submission, session/role/permission checks, authenticated account flows, API calls, destructive actions, real job applications, intrusive security scans, and load testing. Jobs, Resume Builder, college/employer workflows, WhatsApp alerts, and AI assistant are marked Blocked or Not Assessed unless an accessible, safe flow is confirmed.

## 4. Test types

Functional, smoke, negative, boundary (credential required/format boundaries), exploratory, integration (only where observable), regression, usability, and end-to-end review. Cross-browser, mobile/responsive, accessibility, performance, and security testing are proposed follow-up areas; no result is claimed without execution evidence.

## 5. Approach

1. Confirm the pre-production host is available and identify any maintenance notice.
2. Run the six non-destructive Selenium tests in `src/test/java/tests/CampusPeSmokeTest.java`.
3. Capture a case-labeled screenshot for each scenario actually executed; do not create evidence screenshots for blocked or unrun cases.
4. Record actual results, browser/version, date/time, and environment in the execution record after running.
5. Explore available pages without submitting real data; mark unavailable or access-restricted functions Blocked with reason.
6. Re-test any confirmed defect after a fix and retain before/after evidence.

## 6. Entry and exit criteria

Entry: authorized pre-production URL; Chrome/JDK/Maven available; synthetic data ready. Exit: planned safe cases have actual results recorded; at least five automation scenarios have run; defects and limitations are traceable; API/UI findings and QA summary are updated. This package does not meet the execution exit criterion until the suite is run in the authorized environment.

## 7. Risks and controls

- Pre-production behavior or selectors can change. Prefer stable accessible selectors; current site locators may need maintenance.
- Network/SSO/service availability can block outcomes. Record as Blocked rather than Failed.
- Use an `.invalid` synthetic address for the negative check; do not use a real person’s address.
- Never store passwords in source, workbook, screenshots, or reports.
- No account creation, job application, destructive workflow, high-volume traffic, unauthorized API probing, or security scanning.

## 8. Deliverables

This plan, CSV case matrix, execution/evidence report, observation register, API status report, UI/UX findings, QA summary, and runnable Maven Selenium/JUnit source are included.
