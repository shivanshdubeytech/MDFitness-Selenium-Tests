package com.mdfitness.pages;

import com.mdfitness.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Shared wait and element interaction helpers for all Page Objects.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT_SECONDS));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!el.isDisplayed() || !el.isEnabled()) {
                    return false;
                }
                scrollIntoView(el);
                el.click();
                return true;
            } catch (ElementClickInterceptedException ex) {
                return false;
            }
        });
    }

    protected void typeText(By locator, String value) {
        WebElement el = waitForVisible(locator);
        scrollIntoView(el);
        el.clear();
        el.sendKeys(value);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    protected String getValue(By locator) {
        return waitForVisible(locator).getAttribute("value");
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center', inline: 'nearest'});",
                element
        );
    }
}
