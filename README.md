<p align="center">
  <img src="docs/assets/hero-banner.svg" alt="MD Fitness Selenium and TestNG Automation Banner" width="100%"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-007396?style=flat-square&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Selenium-4.33.0-43B02A?style=flat-square&logo=selenium&logoColor=white" alt="Selenium 4.33.0"/>
  <img src="https://img.shields.io/badge/TestNG-7.10.2-FF6C37?style=flat-square" alt="TestNG 7.10.2"/>
  <img src="https://img.shields.io/badge/Maven-3.8%2B-C71A36?style=flat-square&logo=apachemaven&logoColor=white" alt="Apache Maven"/>
  <img src="https://img.shields.io/badge/Tests-8%2F8%20Passing-16A34A?style=flat-square" alt="Tests Passing"/>
</p>

A clean, beginner-friendly **Java + Maven + Selenium WebDriver + TestNG** automation project testing the **MD Fitness** web application. Built using the **Page Object Model (POM)** pattern to keep code structured, simple, and easy to understand.

- **Target Repository:** [shivanshdubeytech/MDFitness](https://github.com/shivanshdubeytech/MDFitness)
- **Live Site Under Test:** [mdfitness-gym.netlify.app](https://mdfitness-gym.netlify.app)
- **Full Documentation:** [docs/PROJECT_DOCUMENTATION.md](docs/PROJECT_DOCUMENTATION.md) | [docs/MDFitness_Project_Documentation_Shivansh_Dubey.pdf](docs/MDFitness_Project_Documentation_Shivansh_Dubey.pdf)
- **Author:** Shivansh Dubey (`AF05376841`)

---

## Covered Selenium Concepts

| # | Concept | Test Class | What Is Tested |
| :-: | --- | --- | --- |
| 1 | **Text** | `TextAndButtonTest` | Reading hero text (`getText`), typing (`sendKeys`), verifying input values (`getAttribute("value")`) |
| 2 | **Button** | `TextAndButtonTest` | Checking visibility/enabled state (`isDisplayed`, `isEnabled`) and clicking submit |
| 3 | **Checkbox** | `CheckboxAndRadioTest` | Checking, unchecking, disabled state, and `isSelected()` on `checkbox-demo.html` (plus live gender radio buttons on the Calculator) |
| 4 | **Click** | `ClickAndKeysTest` | Clicking navbar links, Calculate button, and Member modal trigger |
| 5 | **Keys** | `ClickAndKeysTest` | `CTRL+A`, `BACK_SPACE`, `ENTER`, `TAB`, and `ESCAPE` keyboard actions |
| 6 | **Navigation** | `NavigationTest` | `navigate().to()`, `back()`, `forward()`, and `refresh()` across SPA hash routes |
| 7 | **Manage** | `ManageAndWindowTest`, `BaseTest` | `implicitlyWait()`, `pageLoadTimeout()`, and cookie add / read / delete |
| 8 | **Window** | `ManageAndWindowTest`, `BaseTest` | `setSize()`, `getSize()`, `setPosition()`, `getPosition()`, `maximize()`, and new tab switching |

> **Note on Checkboxes:** The live MD Fitness website uses `<input type="radio">` (Male/Female in the Calorie Calculator) and has no native `<input type="checkbox">` elements. `CheckboxAndRadioTest` verifies the live radio buttons **and** demonstrates real `<input type="checkbox">` interactions using the bundled local fixture `src/test/resources/checkbox-demo.html`.

---

## Architecture & Project Structure

<p align="center">
  <img src="docs/assets/pom-flow.svg" alt="Page Object Model Execution Flow" width="100%"/>
</p>

```text
MDFitness/
├── pom.xml                                            # Maven dependencies & plugins
├── testng.xml                                         # TestNG suite definition
├── .gitignore                                         # Excludes target/, IDE files, logs
├── README.md                                          # Project overview (this file)
├── docs/
│   ├── PROJECT_DOCUMENTATION.md                       # Full 18-section documentation
│   └── MDFitness_Project_Documentation_Shivansh_Dubey.pdf
└── src/
    ├── main/java/com/mdfitness/
    │   ├── config/TestConfig.java                     # Base URL, timeouts, headless flag
    │   └── pages/
    │       ├── BasePage.java                          # Shared waits, click, type, text helpers
    │       ├── HomePage.java                          # Navbar, hero heading, member modal
    │       ├── CalculatorPage.java                    # Radios, age input, calculate, results
    │       └── ContactPage.java                       # Trial pass inputs, TAB helper, submit
    └── test/
        ├── resources/checkbox-demo.html               # Local fixture for checkbox testing
        └── java/com/mdfitness/
            ├── base/BaseTest.java                     # @BeforeMethod/@AfterMethod & sleep helper
            └── tests/
                ├── TextAndButtonTest.java             # TC01
                ├── CheckboxAndRadioTest.java          # TC02, TC03
                ├── ClickAndKeysTest.java              # TC04, TC05
                ├── NavigationTest.java                # TC06
                └── ManageAndWindowTest.java           # TC07, TC08
```

---

## Test Cases Summary

| ID | Method | Focus | Expected Result |
| :-: | --- | --- | --- |
| TC01 | `testTextAndButton()` | Text & Button | Hero text present, form values match, confirmation banner displayed |
| TC02 | `verifyGenderRadioSelectionOnLiveSite()` | Radio (Live) | Switches Male → Female and updates calculated target calories |
| TC03 | `verifyCheckboxCheckUncheckAndDisabledState()` | Checkbox | Checks two boxes, unchecks one, verifies disabled state & summary text |
| TC04 | `testClick()` | Click | Nav link, Calculate button, and Member auth modal all respond |
| TC05 | `testKeys()` | Keys | `CTRL+A`+`BACK_SPACE` edits age, `ENTER` recalculates, `TAB` focuses email, `ESCAPE` closes modal |
| TC06 | `verifyNavigateToBackForwardAndRefresh()` | Navigation | `to()`, `back()`, `forward()`, and `refresh()` keep the right section visible |
| TC07 | `verifyManageTimeoutsAndCookies()` | Manage | Timeouts read back accurately; cookie added, retrieved, and deleted |
| TC08 | `verifyWindowSizePositionAndTabSwitch()` | Window | Window resized, moved, maximized, and second tab opened/closed cleanly |

> **Verified Execution (prior to visual `sleep()` demo pauses):** `8/8 passed` (`Failures: 0, Errors: 0, Skipped: 0`, `41.25 s`) in visible Chrome and `8/8 passed` in headless Chrome.

---

## Prerequisites

- **JDK 21+**
- **Apache Maven 3.8+** (or Eclipse / IntelliJ built-in Maven support)
- **Google Chrome** (Selenium Manager automatically downloads matching ChromeDriver)
- Internet access for initial Maven dependencies and live site testing

---

## How to Run

### Option 1: From Terminal (with Maven)
```bash
# Run in visible Chrome (with demo sleep pauses)
mvn test

# Run in headless Chrome (no visible browser window)
mvn test -Dheadless=true

# Run against a local copy of MD Fitness
mvn test -DbaseUrl=http://localhost:3000
```

### Option 2: From Eclipse / IntelliJ IDEA
1. Import `MDFitness` as an **Existing Maven Project**.
2. Wait for Maven dependencies (`selenium-java`, `testng`, `slf4j-simple`) to download.
3. Right-click `testng.xml` → **Run As → TestNG Suite** (or `pom.xml` → **Run As → Maven test**).
4. Inspect generated reports under `target/surefire-reports/emailable-report.html`.

---

## Documentation & Reports

- **Markdown Documentation:** [docs/PROJECT_DOCUMENTATION.md](docs/PROJECT_DOCUMENTATION.md)
- **PDF Documentation:** [docs/MDFitness_Project_Documentation_Shivansh_Dubey.pdf](docs/MDFitness_Project_Documentation_Shivansh_Dubey.pdf)
- **Generated TestNG Report (after run):** `target/surefire-reports/emailable-report.html`
