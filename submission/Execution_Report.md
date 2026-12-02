# Execution and Evidence Report

## Execution status

The IntelliJ terminal run of `mvn -o -B test` completed on 2026-12-02 at 09:00:33 IST: **6 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS** (300.0 seconds). The compile-only command `mvn -o -B -DskipTests test` also completed with BUILD SUCCESS. Official Surefire text/XML reports and a screenshot of the IntelliJ terminal are included in `evidence/`.

The Maven reload in IntelliJ cleared the Java error count to zero (five IDE warnings remained at the time of checking). The compile check and JUnit run are captured in `evidence/Terminal_Test_Compile_IntelliJ.png` and `evidence/Terminal_Automated_Test_IntelliJ.png`.

The six UI scenarios were also manually reproduced in the live pre-production browser with synthetic values. Both automated and manual screenshots are included for these six cases. The suite does not attempt a successful login or submit account creation.

| Case | Result | Observed outcome | Evidence |
|---|---|---|---|
| TC_HOME_001 | Manual + automation Pass | Homepage loaded and displayed its main content. | `evidence/AUTOMATED_TC_HOME_001_Homepage.png`; `evidence/EVIDENCE_HOME_001_Homepage.png` |
| TC_LOGIN_001 | Manual + automation Pass | Sign-in modal showed email and password fields. | `evidence/AUTOMATED_TC_LOGIN_001_SignInForm.png`; `evidence/EVIDENCE_LOGIN_001_SignInForm.png` |
| TC_LOGIN_002 | Manual + automation Pass | Synthetic `.invalid` address was rejected with “Email or password is incorrect.” | `evidence/AUTOMATED_TC_LOGIN_002_Invalid_Credentials.png`; `evidence/EVIDENCE_LOGIN_002_Invalid_Credentials.png` |
| TC_LOGIN_003 | Manual + automation Pass | Both fields were empty and the Sign In button was disabled. | `evidence/AUTOMATED_TC_LOGIN_003_Empty_Credentials.png`; `evidence/EVIDENCE_LOGIN_003_Empty_Credentials.png` |
| TC_LOGIN_005 | Manual + automation Pass | Malformed email set `typeMismatch`; Sign In remained disabled. | `evidence/AUTOMATED_TC_LOGIN_005_Invalid_Email.png`; `evidence/EVIDENCE_LOGIN_005_Invalid_Email.png` |
| TC_SIGNUP_001 | Manual + automation Pass | Sign Up entry was visible in the mobile navigation menu. | `evidence/AUTOMATED_TC_SIGNUP_001_Entry.png`; `evidence/EVIDENCE_SIGNUP_001_Entry.png` |

## Supplied evidence reviewed

| Artifact | What it shows | Assessment |
|---|---|---|
| `evidence/TC_LOGIN_002_Invalid_Credentials.png` | Earlier supplied sign-in modal with an inline “Email or password is incorrect.” message | Supports a prior invalid-login rejection; its original execution time is unavailable. |
| `evidence/TC_LOGIN_003_Empty_Credentials.png` | Earlier supplied empty email/password fields and a disabled Sign In button | Supports an empty-form state; does not show a submit attempt. |
| Supplied `TC_LOGIN_004_Valid_Login.png` (not bundled) | Sign-in modal with partially entered email and masked password; still on the form | Does not demonstrate a completed or successful login. Do not report as a pass. |

These files are provided evidence, not independently reproduced results. The valid-login screenshot is not included in the sanitized evidence pack because it exposes part of an email address and does not prove success.

## Current case results

Use `Test_Cases.csv` as the authoritative status matrix. Account/API-dependent scenarios remain Blocked; exploratory navigation, jobs, resume, responsive, and accessibility cases remain Not Run.

## Reproduction record template

For each executed case record: case ID, timestamp and timezone, OS, Chrome version, JDK/Maven version, build/commit, actual result, Pass/Fail/Blocked, screenshot or log path, and defect ID. Remove any personal data from captured evidence.
