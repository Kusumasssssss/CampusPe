# CampusPe Assignment: Interview Guide

Use this guide to explain what you actually built and tested. Keep the boundary clear: six UI scenarios passed; API and successful-authentication checks need access that was not provided.

## 1. A short opening summary

> I tested the CampusPe pre-production website using Java, Selenium WebDriver, JUnit 5, and Maven. I created a 15-case test matrix and automated six safe UI smoke and negative scenarios: homepage load, sign-in form visibility, empty-field behavior, malformed-email validation, rejection of a synthetic unknown user, and visibility of the Sign Up entry. I captured screenshots for every automated case and saved Maven Surefire results. The run completed with six tests passing and zero failures or errors. I marked successful login and API checks blocked because I did not have an authorized test account or API specification.

## 2. How the project is organized

- `pom.xml` is the Maven project configuration. It declares Java, Selenium, JUnit, and Maven plugins.
- `src/test/java/tests/CampusPeSmokeTest.java` contains the six JUnit/Selenium tests.
- `submission/Test_Plan.md` explains scope, approach, environment, risks, and exit criteria.
- `submission/Test_Cases.csv` lists 15 scenarios, their expected outcomes, priority, status, and evidence.
- `submission/Execution_Report.md` records actual results and screenshots.
- `submission/Bug_and_Observation_Register.md`, `API_Testing_Report.md`, and `UI_UX_Findings.md` document findings and limitations.
- `submission/Final_QA_Summary.md` summarizes readiness and remaining access-dependent work.
- `submission/evidence/` contains automated and manual screenshots, terminal screenshots, and Surefire reports.

## 3. What each dependency and tool does

| Tool | What it does here | Why it is used |
|---|---|---|
| Java 17 language target | Compiles the test source to Java 17 bytecode. The local IDE/runtime used JDK 25. | Keeps the project compatible with Java 17 or later. |
| Maven | Reads `pom.xml`, compiles the project, resolves dependencies, and runs the test lifecycle. | Reproducible setup and one command to run the suite. |
| Selenium WebDriver 4.54.0 | Drives Chrome: opens the site, finds fields and buttons, types synthetic values, reads UI state, and takes screenshots. | Browser-level functional testing. |
| JUnit Jupiter 5.12.2 | Provides `@Test`, `@BeforeEach`, `@AfterEach`, and assertions. | Organizes cases and reports pass/fail/error results. |
| Maven Compiler Plugin 3.14.1 | Compiles production and test source using `--release 17`. | Makes the configured Java target explicit. |
| Maven Surefire Plugin 3.5.6 | Finds and runs JUnit tests during Maven's `test` phase, then writes XML/text reports. | Automated test execution and machine-readable results. |
| Selenium Manager / ChromeDriver | Connects Selenium to a local Chrome browser. The test also supports a remote WebDriver URL. | Browser control without embedding credentials or a driver binary in source. |

`maven-resources-plugin` copies resource files during Maven's build. There are no special test resources in this project today.

## 4. What happens when the tests run

1. IntelliJ imports `pom.xml`; Maven makes Selenium and JUnit available to the project.
2. Run `mvn test` from the project root. Maven compiles the code and Surefire discovers `CampusPeSmokeTest`.
3. JUnit calls `startBrowser()` before each test. It creates a ChromeDriver session, or a RemoteWebDriver session if `webdriver.remote.url` is configured.
4. The test opens the pre-production URL. The URL can be overridden using `-Dcampuspe.baseUrl=...`.
5. Selenium locates controls by visible button text or the email/password placeholders, then checks visible state or enters synthetic test data.
6. JUnit assertions compare actual behavior to expected behavior. If an assertion fails, the case is reported as a failure; if setup/browser control fails, it is reported as an error.
7. `saveScreenshot()` captures the browser through Selenium's `TakesScreenshot` interface and writes a case-named PNG under `submission/evidence/`.
8. JUnit calls `closeBrowser()` after each case. `driver.quit()` closes the full browser session so tests do not leave Chrome running.
9. Surefire writes `TEST-tests.CampusPeSmokeTest.xml` and `tests.CampusPeSmokeTest.txt` under `target/surefire-reports/`.

The recorded command was `mvn -o -B test`: `-o` uses already available dependencies without contacting Maven Central, and `-B` uses non-interactive batch output. The terminal showed 6 tests, 0 failures, 0 errors, 0 skipped, and BUILD SUCCESS. `mvn -o -B -DskipTests test` was a separate compile check; it does not execute browser tests.

## 5. Explain the six tests

1. **Homepage (`homePageLoads`)**: opens the configured base URL, waits for a non-empty title, checks the URL and visible page body, then saves a screenshot.
2. **Sign-in form (`signInFormIsReachableAndShowsBothFields`)**: opens the homepage, clicks the Sign In entry, waits for the email field, checks that email and password fields are visible, then saves evidence.
3. **Blank credentials (`blankCredentialsKeepSignInDisabled`)**: checks both values start empty and the form's Sign In button is disabled. During manual inspection, the inputs were not marked HTML `required`; the observed expected behavior was the disabled submit button, so the assertion tests that behavior directly.
4. **Malformed email (`malformedEmailIsRejectedByBrowserValidation`)**: enters a malformed email and synthetic password, then asks the browser's HTML validity API whether the email input has `typeMismatch`. It should be true, and the screenshot records the invalid value state.
5. **Unknown user (`syntheticUnknownUserIsRejected`)**: submits an address ending in `.invalid` and a synthetic password. `.invalid` is a reserved non-routable domain, so this does not use a real person's address. The test waits for an error such as “incorrect,” “invalid,” or “required,” asserts that rejection appears, and captures it.
6. **Sign-up entry (`signUpEntryPointIsAvailable`)**: verifies that the Sign Up entry is actionable and visible. It does not create an account or submit a form.

## 6. How to describe selectors and waits

- `By.cssSelector("input[placeholder='you@example.com']")` selects the email input by its placeholder attribute.
- The password input is selected the same way.
- `By.xpath("//button[normalize-space()='Sign In'] | //a[normalize-space()='Sign In']")` matches a button or link with the visible Sign In label. `normalize-space()` ignores surrounding whitespace.
- `findElements()` returns a list. The sign-in dialog can coexist with the page's header Sign In entry, so `formSignInButton()` chooses the last matching button as the form button.
- `WebDriverWait` is an explicit wait: it waits up to 15 seconds for a specific condition, such as a field becoming visible. The page-load timeout is 30 seconds. No implicit wait is configured.
- A stronger future selector would be an application-supported stable `data-testid` or accessible role/name, rather than a generated CSS class or placeholder text.

## 7. How to explain evidence and results

- The automated PNG names begin `AUTOMATED_TC_` and match each automated case ID.
- `Terminal_Automated_Test_IntelliJ.png` shows the actual IntelliJ terminal result.
- `Surefire_Results.txt` and `Surefire_Results.xml` provide text and XML result formats.
- The separate `EVIDENCE_` screenshots are manual reproductions. The two screenshots without those prefixes were supplied earlier with the project.
- The image named as valid login does not show a completed login, so it is not counted as a pass.
- No reproducible product bug was confirmed. The checked “Remember me” default is recorded as a UX observation for product confirmation, not a confirmed defect.

## 8. What remains outside the tested scope

- Successful login, session persistence/logout, roles, and permissions: blocked until an authorized test account is provided through an approved channel.
- API checks: blocked until an approved API specification, endpoint, and authorization scope are provided. No endpoints were guessed or probed.
- Registration submission, real job applications, destructive workflows, high-volume testing, and intrusive security testing were intentionally excluded.
- Jobs, Resume Builder, broad navigation, cross-browser, responsive breakpoints, and accessibility require additional safe test coverage.

If asked about the 15-case matrix, say that it is the total planned coverage. Six cases have passing execution results; the other cases are marked Not Run or Blocked in the CSV. Do not say all 15 passed.

## 9. Common interview questions

**Why Selenium?**  
The target is a website and Selenium lets the tests exercise the browser UI the same way a user does.

**Why JUnit?**  
JUnit gives each scenario a separate test lifecycle, assertions, and a standard test report that Maven Surefire can collect.

**Why use `@BeforeEach` and `@AfterEach`?**  
Each case gets a fresh browser session. The `@AfterEach` cleanup closes it even if an assertion fails.

**Why explicit waits instead of `Thread.sleep()`?**  
Explicit waits continue as soon as the expected element or condition is ready and stop after a known timeout. Fixed sleeps waste time and can still be too short on a slow page.

**What is the difference between a failure and an error in Surefire?**  
A failure means the test ran but an assertion did not match. An error means the test could not complete, for example because browser setup or a locator threw an exception. This run had zero of both.

**Why is valid login not covered?**  
No authorized test account was supplied. Using a guessed or personal account would be unsafe and would not be reproducible. The positive-authentication case is listed as Blocked.

**How would you improve this next?**  
Ask the application team for stable test IDs and a dedicated synthetic account/API specification. Add Page Objects if the suite grows, parameterize the negative input cases, test logout/session behavior, run against supported browsers in CI, and add accessibility checks.

## 10. A simple demo order

1. Show `pom.xml` and identify Selenium/JUnit plus the compiler and Surefire plugins.
2. Open `CampusPeSmokeTest.java`; explain the lifecycle methods and one positive and one negative test.
3. Show one automated screenshot for invalid login and the terminal screenshot with the 6/6 result.
4. Open `Test_Cases.csv` and explain the difference between Pass, Not Run, and Blocked.
5. Finish with the API/account limitations and the next steps to extend the coverage.
