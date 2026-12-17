package com.mdfitness.tests;

import com.mdfitness.base.BaseTest;
import com.mdfitness.pages.CalculatorPage;
import com.mdfitness.pages.ContactPage;
import com.mdfitness.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests CLICK and KEYS (CTRL+A, BACK_SPACE, ENTER, TAB, ESCAPE).
 */
public class ClickAndKeysTest extends BaseTest {

    @Test(description = "Verify click() on navigation link, calculate button, and modal button")
    public void testClick() {
        HomePage homePage = new HomePage(driver);
        homePage.clickNavLink("#calculator");
        sleep(800);

        CalculatorPage calculatorPage = new CalculatorPage(driver);
        calculatorPage.clickCalculate();
        sleep(1000);
        Assert.assertTrue(calculatorPage.getTargetCaloriesText().contains("kcal"), "Calories text should show kcal.");

        homePage.openAuthModal();
        sleep(1200);
        Assert.assertTrue(homePage.isAuthModalOpen(), "Auth modal should open on click.");
    }

    @Test(description = "Verify Keys: CTRL+A, BACK_SPACE, ENTER, TAB, and ESCAPE")
    public void testKeys() {
        HomePage homePage = new HomePage(driver);

        // Replace text with CTRL+A + BACK_SPACE and submit with ENTER
        homePage.clickNavLink("#calculator");
        CalculatorPage calculatorPage = new CalculatorPage(driver);
        String beforeEnter = calculatorPage.getBmrText();
        calculatorPage.replaceAgeWithKeys("30");
        sleep(800);
        Assert.assertEquals(calculatorPage.getAgeValue(), "30");

        calculatorPage.submitWithEnterKey();
        sleep(1000);
        Assert.assertNotEquals(calculatorPage.getBmrText(), beforeEnter, "ENTER should recalculate BMR.");

        // Move focus from Name to Email using TAB
        homePage.clickNavLink("#contact");
        ContactPage contactPage = new ContactPage(driver);
        contactPage.tabFromNameToEmail("Asha Mehta", "asha.mehta@example.com");
        sleep(1000);
        Assert.assertEquals(contactPage.getNameValue(), "Asha Mehta");
        Assert.assertEquals(contactPage.getEmailValue(), "asha.mehta@example.com");

        // Close modal using ESCAPE
        homePage.openAuthModal();
        sleep(1000);
        Assert.assertTrue(homePage.isAuthModalOpen(), "Auth modal should open.");
        homePage.closeAuthModalWithEscape();
        sleep(1000);
        Assert.assertFalse(homePage.isAuthModalOpen(), "ESCAPE should close the auth modal.");
    }
}
