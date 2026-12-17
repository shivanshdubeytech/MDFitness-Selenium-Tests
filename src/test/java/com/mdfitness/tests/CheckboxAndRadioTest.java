package com.mdfitness.tests;

import com.mdfitness.base.BaseTest;
import com.mdfitness.pages.CalculatorPage;
import com.mdfitness.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.URL;

/**
 * Demonstrates Selenium CHECKBOX and RADIO selection controls using isSelected() and click().
 *
 * Note: The live MD Fitness site uses <input type="radio"> (Male/Female in the Calorie Calculator)
 * and does not include native <input type="checkbox"> elements. To satisfy both accuracy and the
 * assignment's checkbox requirement:
 *   1. verifyGenderRadioSelectionOnLiveSite() tests MD Fitness's real radio buttons.
 *   2. verifyCheckboxCheckUncheckAndDisabledState() tests real <input type="checkbox"> elements
 *      using the bundled local fixture at src/test/resources/checkbox-demo.html.
 */
public class CheckboxAndRadioTest extends BaseTest {

    @Test(description = "Verify Male/Female radio button selection on live MD Fitness calculator")
    public void verifyGenderRadioSelectionOnLiveSite() {
        HomePage homePage = new HomePage(driver);
        homePage.clickNavLink("#calculator");
        sleep(800);

        CalculatorPage calculatorPage = new CalculatorPage(driver);
        Assert.assertTrue(calculatorPage.isMaleSelected(), "Male radio should be selected by default.");
        Assert.assertFalse(calculatorPage.isFemaleSelected(), "Female radio should not be selected initially.");

        calculatorPage.selectFemale();
        sleep(1000);
        Assert.assertTrue(calculatorPage.isFemaleSelected(), "Female radio should become selected after click.");
        Assert.assertFalse(calculatorPage.isMaleSelected(), "Male radio should be deselected when Female is chosen.");

        String caloriesBefore = calculatorPage.getTargetCaloriesText();
        calculatorPage.clickCalculate();
        String caloriesAfterFemale = calculatorPage.getTargetCaloriesText();
        Assert.assertNotEquals(
                caloriesAfterFemale,
                caloriesBefore,
                "Recalculating with Female selected should update target calories."
        );
        sleep(1200);
    }

    @Test(description = "Verify real checkbox check, uncheck, multi-select, and disabled state")
    public void verifyCheckboxCheckUncheckAndDisabledState() throws Exception {
        URL fixtureUrl = getClass().getClassLoader().getResource("checkbox-demo.html");
        Assert.assertNotNull(fixtureUrl, "checkbox-demo.html fixture must exist in src/test/resources.");

        driver.get(fixtureUrl.toURI().toString());
        sleep(1000);

        WebElement personalTraining = driver.findElement(By.id("chkPersonalTraining"));
        WebElement steamAccess = driver.findElement(By.id("chkSteamAccess"));
        WebElement dietPlan = driver.findElement(By.id("chkDietPlan"));
        WebElement disabledOption = driver.findElement(By.id("chkDisabledOption"));
        WebElement summary = driver.findElement(By.id("summary"));

        // Verify initial states
        Assert.assertFalse(personalTraining.isSelected(), "Personal Training should start unchecked.");
        Assert.assertTrue(steamAccess.isSelected(), "Steam Access should start checked.");
        Assert.assertFalse(dietPlan.isSelected(), "Diet Plan should start unchecked.");
        Assert.assertFalse(disabledOption.isEnabled(), "VIP Locker checkbox should be disabled.");

        // Check two unchecked boxes
        if (!personalTraining.isSelected()) {
            personalTraining.click();
        }
        if (!dietPlan.isSelected()) {
            dietPlan.click();
        }
        sleep(1000);
        Assert.assertTrue(personalTraining.isSelected(), "Personal Training should now be checked.");
        Assert.assertTrue(dietPlan.isSelected(), "Diet Plan should now be checked.");

        // Uncheck the box that started checked
        if (steamAccess.isSelected()) {
            steamAccess.click();
        }
        sleep(1200);
        Assert.assertFalse(steamAccess.isSelected(), "Steam Access should now be unchecked.");

        // Verify live summary text reflects the exact selected checkboxes
        Assert.assertEquals(summary.getText(), "Selected: Personal Training, Diet Plan");
    }
}
