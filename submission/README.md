# CampusPe software testing assignment

This folder contains a submission pack for the CampusPe pre-production assignment. It includes a test plan, case matrix, evidence-based execution record, defect/observation register, API status, UI/UX notes, QA summary, and the Maven Selenium/JUnit project at the repository root.

## Run the automated suite

Requirements: JDK 17 or later, Maven 3.8+, Google Chrome, network access to Maven Central for dependencies, and access to the CampusPe pre-production site. Selenium Manager resolves ChromeDriver automatically.

From the project root run:

```powershell
mvn test
```

To use a different authorized pre-production URL:

```powershell
mvn test "-Dcampuspe.baseUrl=https://preprod-5927.campuspe.com/"
```

JUnit XML/text results are written under `target/surefire-reports/`. The suite uses only read-only page visits, browser-side validation, and a synthetic non-routable `.invalid` email for a negative authentication check. It does not create accounts or attempt a successful login.

## Important execution note

The six JUnit scenarios ran successfully from IntelliJ's terminal: 6 passed, 0 failed, 0 errors. Each has an automated screenshot in `evidence/`, alongside manual screenshots, terminal screenshots, and Surefire result files. The API check and successful-login/session flows remain blocked because approved API details and a test account were not supplied. Do not commit credentials.

## Contents

- `Test_Plan.md` - scope, approach, environment, risks, entry/exit criteria.
- `Test_Cases.csv` - importable case matrix with expected results and current execution status.
- `Execution_Report.md` - evidence inventory and honest run status.
- `evidence/Terminal_Automated_Test_IntelliJ.png` - IntelliJ terminal showing the 6/6 test result.
- `evidence/Surefire_Results.txt` and `evidence/Surefire_Results.xml` - JUnit execution results.
- `Bug_and_Observation_Register.md` - evidence-based observations and follow-up items.
- `API_Testing_Report.md` - API checks and access limitations.
- `UI_UX_Findings.md` - observed interface findings and unverified coverage.
- `Final_QA_Summary.md` - release-readiness view and outstanding work.
- `Interview_Guide.md` - step-by-step explanation, demo order, and sample answers for an interview.
- `../src/test/java/tests/CampusPeSmokeTest.java` - six JUnit Selenium scenarios.
- `evidence/` - six automated screenshots, six manual screenshots, terminal evidence, Surefire reports, and two supplied login screenshots. The valid-login-named screenshot is excluded because it exposes part of an email address and does not show a completed login.
