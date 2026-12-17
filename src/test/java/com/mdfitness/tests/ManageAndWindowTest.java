package com.mdfitness.tests;

import com.mdfitness.base.BaseTest;
import com.mdfitness.config.TestConfig;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Demonstrates Selenium MANAGE (timeouts, cookies) and
 * WINDOW (maximize, getSize, setSize, getPosition, setPosition, new tab switch) operations.
 */
public class ManageAndWindowTest extends BaseTest {

    @Test(description = "Verify driver.manage() timeouts and cookie add, read, delete")
    public void verifyManageTimeoutsAndCookies() {
        // 1. Update and read back timeouts via manage().timeouts()
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT_SECONDS));

        Duration configuredImplicit = driver.manage().timeouts().getImplicitWaitTimeout();
        Duration configuredPageLoad = driver.manage().timeouts().getPageLoadTimeout();

        Assert.assertEquals(configuredImplicit, Duration.ofSeconds(TestConfig.IMPLICIT_WAIT_SECONDS));
        Assert.assertEquals(configuredPageLoad, Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT_SECONDS));

        // 2. Add, verify, and delete cookies via manage()
        Cookie demoCookie = new Cookie("mdfitness_test", "active");
        driver.manage().addCookie(demoCookie);

        Cookie retrieved = driver.manage().getCookieNamed("mdfitness_test");
        Assert.assertNotNull(retrieved, "Added cookie should be retrievable.");
        Assert.assertEquals(retrieved.getValue(), "active");

        driver.manage().deleteCookieNamed("mdfitness_test");
        Assert.assertNull(driver.manage().getCookieNamed("mdfitness_test"), "Deleted cookie should be null.");
    }

    @Test(description = "Verify driver.manage().window() size, position, maximize, and tab switching")
    public void verifyWindowSizePositionAndTabSwitch() {
        // 1. Resize window with setSize() and verify with getSize()
        Dimension targetSize = new Dimension(1280, 800);
        driver.manage().window().setSize(targetSize);
        sleep(1000);
        Dimension actualSize = driver.manage().window().getSize();
        Assert.assertTrue(actualSize.getWidth() >= 1000, "Window width should reflect resize.");
        Assert.assertTrue(actualSize.getHeight() >= 700, "Window height should reflect resize.");

        // 2. Move window with setPosition() and read with getPosition()
        driver.manage().window().setPosition(new Point(40, 40));
        sleep(1000);
        Point position = driver.manage().window().getPosition();
        Assert.assertNotNull(position, "Window position should not be null.");

        // 3. Maximize window (note: Chrome headless uses a compact virtual screen size)
        driver.manage().window().maximize();
        sleep(1000);
        Dimension maximizedSize = driver.manage().window().getSize();
        Assert.assertTrue(
                maximizedSize.getWidth() > 0 && maximizedSize.getHeight() > 0,
                "Maximized window dimensions should be positive, got: " + maximizedSize
        );

        // 4. Open a second tab, switch to it, close it, and return to the original window
        String mainHandle = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB);
        Assert.assertEquals(driver.getWindowHandles().size(), 2, "Two tabs should be open.");

        driver.get(TestConfig.getBaseUrl() + "/#pricing");
        Assert.assertTrue(driver.getCurrentUrl().contains("#pricing"), "New tab should open pricing route.");
        sleep(1200);

        driver.close();
        driver.switchTo().window(mainHandle);
        sleep(1000);
        Assert.assertEquals(driver.getWindowHandles().size(), 1, "Only the original tab should remain.");
        Assert.assertTrue(driver.getTitle().contains("MD Fitness"), "Focus should return to the original MD Fitness tab.");
    }
}
