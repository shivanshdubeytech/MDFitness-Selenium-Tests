package com.mdfitness.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for MD Fitness navbar, hero heading, and member modal.
 */
public class HomePage extends BasePage {

    private final By heroHeading = By.cssSelector("#page-home h1");
    private final By authButton = By.id("authBtn");
    private final By authModal = By.id("authModal");
    private final By authEmailInput = By.id("authEmail");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getHeroHeadingText() {
        return getText(heroHeading);
    }

    public void clickNavLink(String sectionHash) {
        click(By.cssSelector("header nav a.nav-link[href='" + sectionHash + "']"));
    }

    public boolean isSectionVisible(String sectionId) {
        return waitForVisible(By.id(sectionId)).isDisplayed();
    }

    public void openAuthModal() {
        click(authButton);
        waitForVisible(authModal);
    }

    public boolean isAuthModalOpen() {
        return driver.findElement(authModal).isDisplayed();
    }

    public void closeAuthModalWithEscape() {
        waitForVisible(authEmailInput).sendKeys(Keys.ESCAPE);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(authModal));
    }
}
