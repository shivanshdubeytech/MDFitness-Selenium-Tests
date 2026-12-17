package com.mdfitness.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the Free Trial Day Pass form (#contact).
 */
public class ContactPage extends BasePage {

    private final By nameInput = By.id("name");
    private final By emailInput = By.id("email");
    private final By phoneInput = By.id("phone");
    private final By submitButton = By.cssSelector("#contactForm button[type='submit']");
    private final By formSuccess = By.id("formSuccess");

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        typeText(nameInput, name);
    }

    public void enterEmail(String email) {
        typeText(emailInput, email);
    }

    public void enterPhone(String phone) {
        typeText(phoneInput, phone);
    }

    public void tabFromNameToEmail(String name, String email) {
        WebElement field = waitForVisible(nameInput);
        scrollIntoView(field);
        field.clear();
        field.sendKeys(name, Keys.TAB, email);
    }

    public String getNameValue() {
        return getValue(nameInput);
    }

    public String getEmailValue() {
        return getValue(emailInput);
    }

    public boolean isSubmitButtonEnabled() {
        WebElement btn = waitForVisible(submitButton);
        return btn.isDisplayed() && btn.isEnabled();
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public String getSuccessMessageText() {
        return getText(formSuccess);
    }
}
