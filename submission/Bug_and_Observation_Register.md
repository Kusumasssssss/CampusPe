# Bug and Observation Register

No reproducible product defect is confirmed from the supplied artifacts alone. Avoid filing guesses as confirmed bugs.

| ID | Type / Priority | Finding | Evidence and impact | Status / next step |
|---|---|---|---|---|
| OBS-001 | UX observation / P3 | “Remember me” appears checked by default on the sign-in form in the supplied empty-form screenshot. | The screenshot shows a checked option before credentials are entered. This could surprise users on shared devices; confirm intended default and persistence behavior. | Needs product confirmation and a controlled persistence test. |
| OBS-002 | Evidence gap / N/A | Valid-login-named screenshot shows credentials partially entered while the sign-in dialog remains open. | No authenticated URL/page or success state is visible; it is not evidence of successful login. | Re-run only with an authorized test account; capture the post-login state and redact identity. |
| OBS-003 | Automation maintainability / P3 | Existing scripts depend on a generated CSS class for the homepage Sign In control and fixed button indexing. | These selectors can break after harmless UI styling/order changes, obscuring product regressions. | Prefer stable accessible labels, roles, or test IDs. Confirm selectors against the current DOM before execution. |

## Defect report template

For a confirmed defect, add: title, unique ID, severity, priority, environment/build, preconditions, numbered reproduction steps, expected result, actual result, frequency, user impact, evidence path, and retest outcome. No severity-rated product bug is asserted in this package.
