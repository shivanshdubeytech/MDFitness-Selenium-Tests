# PROJECT DOCUMENTATION

## MD Fitness Web Application Automation Testing Using Java, Selenium, Maven and TestNG

| Field | Details |
| --- | --- |
| **Student Name** | Shivansh Dubey |
| **AF Code** | AF05376841 |
| **Project Type** | Automated Web UI Testing |
| **Technology Stack** | Java 21, Selenium WebDriver 4.33.0, TestNG 7.10.2, Apache Maven |
| **Development Environment** | Eclipse IDE / VS Code |
| **Project Level** | Beginner |
| **Document Version** | 1.0 |
| **Target Application** | [https://mdfitness-gym.netlify.app](https://mdfitness-gym.netlify.app) ([Source](https://github.com/shivanshdubeytech/MDFitness)) |

---

## 1. Project Overview

### 1.1 Project Title
MD Fitness Web Application Automation Testing Using Java, Selenium, Maven and TestNG.

### 1.2 Introduction
This project automates core browser interactions against the **MD Fitness** web application using **Java**, **Selenium WebDriver**, **TestNG**, and **Apache Maven**. It follows a simplified **Page Object Model (POM)** structure so locators, waits, configuration, and test logic stay cleanly separated and easy to read.

### 1.3 Problem Statement
Manually clicking through forms, buttons, selection controls, keyboard shortcuts, browser history, and window actions after every change is repetitive and error-prone. An automated Selenium + TestNG suite repeats these checks consistently and produces structured reports.

### 1.4 Objectives
- Automate the 8 core Selenium operations: **text**, **button**, **checkbox**, **click**, **keys**, **navigation**, **manage**, and **window**.
- Organize code cleanly using the **Page Object Model (POM)** pattern.
- Use TestNG annotations (`@BeforeMethod`, `@Test`, `@AfterMethod`) and assertions (`Assert`).
- Manage dependencies, compilation, and execution with Apache Maven and `testng.xml`.
- Generate clean, repeatable Surefire/TestNG execution reports.

### 1.5 Project Scope
The project automates browser UI interactions for the live MD Fitness SPA (`https://mdfitness-gym.netlify.app`) plus a small local HTML fixture (`src/test/resources/checkbox-demo.html`) for native `<input type="checkbox">` coverage. It does not modify the target website, backend, or database.

---

## 2. Functional Requirements

| Module | Description |
| --- | --- |
| **Text Handling** | Read hero heading text, enter text into form fields, and verify typed values. |
| **Button Handling** | Verify button visibility/enabled state and click form submission buttons. |
| **Checkbox & Radio** | Test native checkbox check/uncheck/disabled states and live Male/Female radio selection. |
| **Click Actions** | Click navigation links, Calculate button, and Member modal trigger. |
| **Keyboard Keys** | Perform `CTRL+A`, `BACK_SPACE`, `ENTER`, `TAB`, and `ESCAPE` interactions. |
| **Browser Navigation** | Navigate across `#about` and `#calculator` using `to()`, `back()`, `forward()`, and `refresh()`. |
| **Driver Management** | Configure and verify timeouts (`implicitlyWait`, `pageLoadTimeout`) and cookies. |
| **Window Management** | Resize, move, maximize browser window, and switch between tabs. |

### 2.1 Non-Functional Requirements
- **Usability:** Short, beginner-friendly Java classes with clear method names and optional demo `sleep()` pauses.
- **Maintainability:** Separate packages for configuration, page objects, base setup, and test classes.
- **Repeatability:** Maven + `testng.xml` execute the exact same suite on any machine with JDK 21 and Chrome.
- **Accuracy:** Explicit waits (`WebDriverWait`) reduce flakiness caused by transitions and animations.
- **Portability:** Works in visible Chrome by default, headless Chrome with `-Dheadless=true`, or local URLs with `-DbaseUrl=...`.

---

## 3. Technology Stack

| Technology | Version | Purpose |
| --- | --- | --- |
| **Java / JDK** | 21 | Programming language and compilation target |
| **Selenium WebDriver** | 4.33.0 | Browser automation & automatic ChromeDriver setup (Selenium Manager) |
| **TestNG** | 7.10.2 | Test runner, annotations, assertions, and XML suites |
| **Apache Maven** | 3.8+ | Dependency management, build lifecycle, and test execution |
| **Maven Compiler Plugin** | 3.13.0 | Compiles Java 21 source and test classes |
| **Maven Surefire Plugin** | 3.5.2 | Runs `testng.xml` and generates reports |
| **SLF4J Simple** | 2.0.17 | Lightweight test logging implementation |
| **Google Chrome** | Latest | Browser under test (visible and headless modes) |

---

## 4. System Architecture

The project uses a clean **Page Object Model (POM)** architecture separating test intent from DOM locators:

```text
testng.xml
    │
    ▼
Test Classes (TextAndButtonTest, CheckboxAndRadioTest,
              ClickAndKeysTest, NavigationTest, ManageAndWindowTest)
    │  (extends)
    ▼
BaseTest  ──►  TestConfig (URL, timeouts, headless flag)
    │  (passes WebDriver)
    ▼
Page Objects (HomePage, CalculatorPage, ContactPage)
    │  (extends)
    ▼
BasePage (WebDriverWait, click, typeText, getText, getValue, scrollIntoView)
    │
    ▼
Selenium WebDriver (ChromeDriver)  ──►  MD Fitness Site / checkbox-demo.html
```

### 4.1 Program Execution Flow
1. Maven reads `pom.xml`, resolves dependencies, and compiles `src/main` and `src/test`.
2. Surefire launches TestNG using `testng.xml`.
3. Before each `@Test`, `BaseTest.setUp()` starts Chrome, configures timeouts, sizes/maximizes the window, and opens the base URL.
4. The test invokes Page Object methods to interact with the UI and calls TestNG `Assert` checks.
5. After each `@Test`, `BaseTest.tearDown()` executes `driver.quit()` even if an assertion fails.
6. Surefire writes results to `target/surefire-reports/`.

---

## 5. Class Design

### 5.1 `TestConfig.java`
Centralizes the default URL (`https://mdfitness-gym.netlify.app`), explicit wait (`15s`), implicit wait (`5s`), page load timeout (`60s`), and runtime overrides (`-DbaseUrl`, `-Dheadless`).

### 5.2 `BasePage.java`
Abstract parent class shared by all Page Objects. Provides `waitForVisible()`, `click()` (with instant centered scroll and `ElementClickInterceptedException` retry), `typeText()`, `getText()`, `getValue()`, and `scrollIntoView()`.

### 5.3 `HomePage.java`
Handles the hero heading (`getHeroHeadingText()`), navbar routing (`clickNavLink()`), section visibility checks (`isSectionVisible()`), and Member authentication modal (`openAuthModal()`, `isAuthModalOpen()`, `closeAuthModalWithEscape()`).

### 5.4 `CalculatorPage.java`
Encapsulates the Calorie & Macro Calculator: gender radio buttons (`isMaleSelected()`, `isFemaleSelected()`, `selectFemale()`), age keyboard editing (`replaceAgeWithKeys()`), form submission (`clickCalculate()`, `submitWithEnterKey()`), and outputs (`getTargetCaloriesText()`, `getBmrText()`).

### 5.5 `ContactPage.java`
Encapsulates the Free Trial Day Pass form: name, email, and phone entry, `Keys.TAB` navigation (`tabFromNameToEmail()`), value verification, submit button check/click, and success banner reading.

### 5.6 `BaseTest.java`
Manages the `@BeforeMethod` / `@AfterMethod` WebDriver lifecycle, configures `manage().timeouts()` and `manage().window()`, and provides a `sleep(long millis)` helper for readable visual demos.

### 5.7 Test Classes
- `TextAndButtonTest.java` — Tests text input/output and button state/click.
- `CheckboxAndRadioTest.java` — Tests live radio buttons and local `<input type="checkbox">` controls.
- `ClickAndKeysTest.java` — Tests `click()` and `Keys` (`CTRL+A`, `BACK_SPACE`, `ENTER`, `TAB`, `ESCAPE`).
- `NavigationTest.java` — Tests `navigate().to()`, `back()`, `forward()`, and `refresh()`.
- `ManageAndWindowTest.java` — Tests timeouts, cookies, window size/position/maximize, and tab switching.

### 5.8 `pom.xml` & `testng.xml`
`pom.xml` configures Java 21, Selenium 4.33.0, TestNG 7.10.2, SLF4J Simple 2.0.17, and Surefire pointing to `testng.xml`, which lists all 5 test classes.

---

## 6. Module Description

- **Text:** Reads hero text with `getText()`, types into form fields with `sendKeys()`, and checks entered values via `getAttribute("value")`.
- **Button:** Confirms `isDisplayed() && isEnabled()` before clicking the submit button and checking the confirmation banner.
- **Checkbox & Radio:** Verifies `isSelected()`, `isEnabled()`, check/uncheck, and summary text on `checkbox-demo.html`, plus live Male/Female radio switching on the Calculator.
- **Click:** Exercises `click()` on nav links, Calculate button, and the Member modal button.
- **Keys:** Uses `Keys.chord(Keys.CONTROL, "a")`, `Keys.BACK_SPACE`, `Keys.ENTER`, `Keys.TAB`, and `Keys.ESCAPE`.
- **Navigation:** Tests SPA hash routing history (`#about` → `#calculator` → back → forward → refresh).
- **Manage:** Configures and reads back implicit and page-load timeouts, and adds/reads/deletes a test cookie (`mdfitness_test`).
- **Window:** Tests `setSize(1280, 800)`, `getSize()`, `setPosition(40, 40)`, `getPosition()`, `maximize()`, and `switchTo().newWindow(WindowType.TAB)`.

---

## 7. Project Folder Structure

```text
MDFitness/
├── pom.xml
├── testng.xml
├── .gitignore
├── README.md
├── docs/
│   ├── PROJECT_DOCUMENTATION.md
│   └── MDFitness_Project_Documentation_Shivansh_Dubey.pdf
└── src/
    ├── main/java/com/mdfitness/
    │   ├── config/TestConfig.java
    │   └── pages/
    │       ├── BasePage.java
    │       ├── HomePage.java
    │       ├── CalculatorPage.java
    │       └── ContactPage.java
    └── test/
        ├── resources/checkbox-demo.html
        └── java/com/mdfitness/
            ├── base/BaseTest.java
            └── tests/
                ├── TextAndButtonTest.java
                ├── CheckboxAndRadioTest.java
                ├── ClickAndKeysTest.java
                ├── NavigationTest.java
                └── ManageAndWindowTest.java
```

### 7.1 Description of Files

| File | Purpose |
| --- | --- |
| `pom.xml` | Maven build, Java version, dependencies, and Surefire config |
| `testng.xml` | Defines the TestNG suite and test class execution order |
| `TestConfig.java` | Base URL, timeout constants, and headless mode flag |
| `BasePage.java` | Shared wait, scroll, click, type, and text helper methods |
| `HomePage.java` | Page object for header navigation, hero text, and auth modal |
| `CalculatorPage.java` | Page object for Calorie Calculator radios, inputs, and results |
| `ContactPage.java` | Page object for Free Trial Day Pass form and confirmation text |
| `checkbox-demo.html` | Local fixture providing native `<input type="checkbox">` controls |
| `BaseTest.java` | WebDriver setup/teardown and demo `sleep()` helper |
| `src/test/java/.../tests/*.java` | Five concise TestNG classes covering the 8 Selenium concepts |

---

## 8. Development Methodology

1. **Requirement Analysis:** Identify the 8 required Selenium concepts and inspect the MDFitness DOM.
2. **Framework Setup:** Configure Maven, Java 21, Selenium 4.33.0, and TestNG 7.10.2.
3. **POM Design:** Separate config, shared wait helpers, and page-specific locators.
4. **Test Implementation:** Write concise, readable tests mapped directly to each concept.
5. **Simplification:** Remove extra classes and unused methods to keep only requested coverage.
6. **Execution & Fixes:** Resolve headless Chrome viewport sizing, smooth-scroll click interception, and CDN page-load timeout (`60s`).
7. **Documentation:** Record architecture, test cases, verified results, and run instructions.

---

## 9. Synchronization, Validation and Exception Handling

### 9.1 Explicit & Implicit Waits
- **Explicit wait (`WebDriverWait`, 15s):** Waits for element visibility and modal invisibility before assertions.
- **Implicit wait (`5s`):** Applied globally in `BaseTest` via `manage().timeouts()`.
- **Page load timeout (`60s`):** Prevents indefinite hangs from slow external CDN assets.

### 9.2 Click Interception & Headless Handling
- `BasePage.click()` uses `scrollIntoView({behavior: 'instant', block: 'center'})` and retries automatically if `ElementClickInterceptedException` occurs during SPA smooth scrolling.
- `BaseTest.setUp()` sets an explicit `1440×900` window size in headless mode because Chrome headless `maximize()` can shrink below Tailwind's `1024px` desktop navbar breakpoint.

### 9.3 Visual Demo Pauses & Thread Interruption
- `BaseTest.sleep(long millis)` catches `InterruptedException`, restores the thread's interrupt flag (`Thread.currentThread().interrupt()`), and keeps tests easy to watch in visible Chrome.

---

## 10. Testing

### 10.1 Test Cases

| Test ID | Method | Scenario | Expected Result |
| :-: | --- | --- | --- |
| TC01 | `testTextAndButton()` | Read hero text, fill Trial Pass form, check button state, submit | Input values match; success banner mentions Free Trial Day Pass |
| TC02 | `verifyGenderRadioSelectionOnLiveSite()` | Switch Male → Female radio and recalculate | Female selected, Male deselected, target calories change |
| TC03 | `verifyCheckboxCheckUncheckAndDisabledState()` | Check two boxes, uncheck one, inspect disabled box | States and summary text match `"Selected: Personal Training, Diet Plan"` |
| TC04 | `testClick()` | Click `#calculator` link, Calculate button, and Member modal trigger | Calories show `"kcal"`; auth modal opens |
| TC05 | `testKeys()` | Edit age via `CTRL+A`+`BACK_SPACE`, press `ENTER`, use `TAB`, press `ESCAPE` | Age updates, BMR changes, email receives focus, modal closes |
| TC06 | `verifyNavigateToBackForwardAndRefresh()` | `to(#about)` → `to(#calculator)` → `back()` → `forward()` → `refresh()` | Correct route hash and section remain visible at every step |
| TC07 | `verifyManageTimeoutsAndCookies()` | Configure timeouts; add, read, and delete cookie | Timeout values match; cookie found before delete and `null` after |
| TC08 | `verifyWindowSizePositionAndTabSwitch()` | Resize, move, maximize, open `#pricing` tab, close, switch back | Dimensions positive, 2 tabs → 1 tab, focus returns to main tab |

### 10.2 Types of Testing
- **Functional UI Testing:** Verifies user-visible behavior in Chrome.
- **State Validation:** Verifies `isDisplayed()`, `isEnabled()`, and `isSelected()`.
- **Navigation & Browser Control Testing:** Verifies history stack, cookies, timeouts, and window/tab control.
- **Cross-Mode Verification:** Executed in both headless and visible Chrome.

---

## 11. Installation and Execution

### 11.1 Requirements
- JDK 21 or newer
- Apache Maven 3.8+ (or IDE Maven integration)
- Google Chrome installed
- Internet connection for initial Maven download and live site access

### 11.2 Steps to Run
**In Eclipse / IntelliJ IDEA:**
1. Import `MDFitness` as an **Existing Maven Project**.
2. Update Maven project dependencies if prompted.
3. Run `testng.xml` as a **TestNG Suite** (or `pom.xml` as **Maven test**).
4. Open `target/surefire-reports/emailable-report.html`.

**From Command Line:**
```bash
mvn test                                # Visible Chrome
mvn test -Dheadless=true                # Headless Chrome
mvn test -DbaseUrl=http://localhost:3000 # Local server
```

---

## 12. Sample Console Output

Actual output from the verified visible Chrome run (prior to adding demo `sleep()` pauses):

```text
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running TestSuite
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 41.25 s -- in TestSuite
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

---

## 13. Important Testing Calculations

### 13.1 Assertion Comparison
```java
Assert.assertEquals(contactPage.getNameValue(), "Rahul Patil");
```
In TestNG, the first argument is the **actual** value and the second is the **expected** value.

### 13.2 Test Case Distribution

| Test Class | Concepts | Count |
| --- | --- | :-: |
| `TextAndButtonTest` | Text, Button | 1 |
| `CheckboxAndRadioTest` | Radio (live), Checkbox (fixture) | 2 |
| `ClickAndKeysTest` | Click, Keys | 2 |
| `NavigationTest` | Navigation | 1 |
| `ManageAndWindowTest` | Manage, Window | 2 |
| **Total** | **8 Concepts** | **8** |

### 13.3 Pass Percentage
$$\text{Pass Percentage} = \left(\frac{8}{8}\right) \times 100 = 100\%$$

*(Verified before demo `sleep()` pauses were added; pauses only add `800–1500 ms` visual delays between steps.)*

---

## 14. Concepts Demonstrated in This Project

| Concept | Implementation |
| --- | --- |
| **Abstraction** | `BasePage` defines common wait/interaction helpers inherited by pages |
| **Inheritance** | Page classes extend `BasePage`; test classes extend `BaseTest` |
| **Encapsulation** | Private `By` locators exposed through readable public methods |
| **Page Object Model (POM)** | Clean separation between UI locators and test assertions |
| **TestNG Lifecycle** | `@BeforeMethod`, `@Test`, `@AfterMethod(alwaysRun = true)` |
| **WebDriver Synchronization** | `WebDriverWait`, `ExpectedConditions`, implicit and page-load timeouts |
| **Browser Control** | `Keys`, `navigate()`, `manage()`, `window()`, `WindowType.TAB` |

---

## 15. Current Project Limitations

- The live MD Fitness website does not contain native `<input type="checkbox">` controls, so checkbox behavior is demonstrated using `src/test/resources/checkbox-demo.html`.
- Selenium 4.33.0 logs a harmless CDP version warning with Chrome 158 (does not affect WebDriver execution).
- External CDNs (Tailwind/fonts/images) on the live site can occasionally slow initial page load, which is why page-load timeout is set to `60s`.
- Demo `sleep()` pauses lengthen total execution time by roughly 25–30 seconds for readability.
- Tests are configured for Google Chrome only (no Firefox/Edge cross-browser matrix yet).

---

## 16. Future Enhancements

- Add cross-browser execution (`Chrome`, `Edge`, `Firefox`) via TestNG `@Parameters`.
- Integrate ExtentReports or Allure for rich HTML reports with failure screenshots.
- Add `@DataProvider` for data-driven form and calculator testing.
- Make demo sleep duration configurable via `-DsleepMs=...` (set to `0` in CI).
- Run the suite automatically on GitHub Actions using headless Chrome.

---

## 17. Conclusion

This project demonstrates structured **Java + Selenium WebDriver + TestNG + Maven** web automation for **MD Fitness**. Using a minimal Page Object Model architecture, it covers all 8 requested Selenium concepts (**text**, **button**, **checkbox**, **click**, **keys**, **navigation**, **manage**, and **window**) cleanly and reliably, achieving **8/8 passing tests (100%)** in both visible and headless Chrome.

---

## 18. References

- **Oracle Java Documentation:** https://docs.oracle.com/en/java/
- **Selenium Documentation:** https://www.selenium.dev/documentation/
- **TestNG Documentation:** https://testng.org/
- **Apache Maven Documentation:** https://maven.apache.org/
- **Maven Surefire Plugin:** https://maven.apache.org/surefire/maven-surefire-plugin/
- **MD Fitness Repository:** https://github.com/shivanshdubeytech/MDFitness
