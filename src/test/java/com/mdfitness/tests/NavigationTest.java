package com.mdfitness.tests;

import com.mdfitness.base.BaseTest;
import com.mdfitness.config.TestConfig;
import com.mdfitness.pages.HomePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Demonstrates Selenium NAVIGATION methods:
 * navigate().to(), navigate().back(), navigate().forward(), and navigate().refresh().
 */
public class NavigationTest extends BaseTest {

    @Test(description = "Verify browser navigation (to, back, forward, refresh) across SPA hash routes")
    public void verifyNavigateToBackForwardAndRefresh() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT_SECONDS));
        HomePage homePage = new HomePage(driver);
        String baseUrl = TestConfig.getBaseUrl().replaceAll("/+$", "");

        // 1. navigate().to() to About section
        driver.navigate().to(baseUrl + "/#about");
        wait.until(ExpectedConditions.urlContains("#about"));
        Assert.assertTrue(homePage.isSectionVisible("page-about"), "About section should be visible.");
        sleep(1000);

        // 2. navigate().to() to Calculator section
        driver.navigate().to(baseUrl + "/#calculator");
        wait.until(ExpectedConditions.urlContains("#calculator"));
        Assert.assertTrue(homePage.isSectionVisible("page-calculator"), "Calculator section should be visible.");
        sleep(1000);

        // 3. navigate().back() -> returns to About
        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("#about"));
        Assert.assertTrue(homePage.isSectionVisible("page-about"), "Back should return to About section.");
        sleep(1000);

        // 4. navigate().forward() -> returns to Calculator
        driver.navigate().forward();
        wait.until(ExpectedConditions.urlContains("#calculator"));
        Assert.assertTrue(homePage.isSectionVisible("page-calculator"), "Forward should return to Calculator section.");
        sleep(1000);

        // 5. navigate().refresh() -> stays on Calculator route and keeps section visible
        driver.navigate().refresh();
        wait.until(ExpectedConditions.urlContains("#calculator"));
        Assert.assertTrue(homePage.isSectionVisible("page-calculator"), "Calculator section should remain visible after refresh.");
        sleep(1000);
    }
}
