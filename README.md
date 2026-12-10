# Revolt VPS Approvals Automation

Simple layered UI automation framework built with **Java 17**, **Selenium 4**, **TestNG**, and **Gradle** using **Page Object Model (POM)** + **PageFactory**.

## Project Layout

- `src/main/java/com/revolt/vps/config/` — `VpsAutomationConfig.java`
- `src/main/java/com/revolt/vps/driver/` — `DriverFactory.java`, `DriverManager.java`
- `src/main/java/com/revolt/vps/pages/` — `BasePage.java`, `LoginPage.java`, `DashboardPage.java`, `MyApprovalsPage.java`, `ApprovalDetailsPage.java`
- `src/main/java/com/revolt/vps/utils/` — `WaitUtils.java`, `ElementActions.java`
- `src/test/java/com/revolt/vps/` — `BaseTest.java`, `ApprovalsTest.java`
- `src/test/resources/` — `config.properties`, `testng.xml`

## Run Tests

Run the live end-to-end test from VS Code using the **Run VPS approvals automation** task. It prompts for the user ID and a hidden password, then runs the browser visibly.

To run directly from PowerShell:

```powershell
gradle "-PcustomBuildDir=$env:TEMP\VPS_Approvals_Automation_build" clean test
```

Set `VPS_USER_ID` and `VPS_USER_PASSWORD` for non-interactive runs. Gradle prompts for missing values only when it has an interactive console; use the VS Code task when that console is unavailable. Credentials should not be stored in source code or `config.properties`.

Other settings are loaded from `config.properties`, with JVM properties taking precedence over environment variables, and environment variables taking precedence over the file.

The test submits approvals in the VPS portal and continues until no visible pending "View Details" buttons remain. It waits six seconds after each confirmation by default. If the table refills after an approval, the loop continues only when the first pending row changes; it fails if the row remains unchanged or the visible pending-row count increases.

This keeps generated build files outside the OneDrive-synced project folder. If a Gradle daemon still holds files, run `gradle --stop` and retry.

