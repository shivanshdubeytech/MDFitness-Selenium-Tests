package com.mdfitness.base;

import com.mdfitness.config.TestConfig;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base TestNG class inherited by every test class.
 * Demonstrates driver.manage() timeout setup and driver.manage().window() sizing.
 */
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (TestConfig.isHeadless()) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1440,900");
        }

        // Selenium 4.33+ automatically resolves ChromeDriver via Selenium Manager.
        driver = new ChromeDriver(options);

        // Configure browser timeouts via manage()
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT_SECONDS));

        // Configure browser window via manage().window()
        // In Chrome headless mode, maximize() can shrink the viewport to ~800x600,
        // which hides desktop nav links (<1024px), so set an explicit desktop size.
        if (TestConfig.isHeadless()) {
            driver.manage().window().setSize(new Dimension(1440, 900));
        } else {
            driver.manage().window().maximize();
        }

        // Open the live MD Fitness web application
        driver.get(TestConfig.getBaseUrl());
    }

    protected void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
