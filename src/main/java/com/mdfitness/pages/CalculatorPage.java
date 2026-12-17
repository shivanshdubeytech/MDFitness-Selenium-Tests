package com.mdfitness.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the Calorie & Macro Calculator section (#calculator).
 */
public class CalculatorPage extends BasePage {

    private final By maleRadio = By.cssSelector("input[name='calcGender'][value='male']");
    private final By femaleRadio = By.cssSelector("input[name='calcGender'][value='female']");
    private final By ageInput = By.id("calcAge");
    private final By heightInput = By.id("calcHeight");
    private final By calculateButton = By.cssSelector("#fitnessCalorieForm button[type='submit']");
    private final By targetCalories = By.id("resTargetCalories");
    private final By bmrText = By.id("resBmr");

    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    public boolean isMaleSelected() {
        return driver.findElement(maleRadio).isSelected();
    }

    public boolean isFemaleSelected() {
        return driver.findElement(femaleRadio).isSelected();
    }

    public void selectFemale() {
        WebElement radio = driver.findElement(femaleRadio);
        scrollIntoView(radio);
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    public void replaceAgeWithKeys(String age) {
        WebElement input = waitForVisible(ageInput);
        scrollIntoView(input);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE, age);
    }

    public String getAgeValue() {
        return getValue(ageInput);
    }

    public void clickCalculate() {
        click(calculateButton);
    }

    public void submitWithEnterKey() {
        waitForVisible(heightInput).sendKeys(Keys.ENTER);
    }

    public String getTargetCaloriesText() {
        return getText(targetCalories);
    }

    public String getBmrText() {
        return getText(bmrText);
    }
}
