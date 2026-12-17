package com.mdfitness.tests;

import com.mdfitness.base.BaseTest;
import com.mdfitness.pages.ContactPage;
import com.mdfitness.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests TEXT (sendKeys, getAttribute, getText) and BUTTON (isDisplayed, isEnabled, click).
 */
public class TextAndButtonTest extends BaseTest {

    @Test(description = "Verify text input/reading and submit button on MD Fitness")
    public void testTextAndButton() {
        HomePage homePage = new HomePage(driver);
        Assert.assertFalse(homePage.getHeroHeadingText().isBlank(), "Hero text should not be empty.");

        homePage.clickNavLink("#contact");
        sleep(800);

        ContactPage contactPage = new ContactPage(driver);
        Assert.assertTrue(contactPage.isSubmitButtonEnabled(), "Submit button should be enabled.");

        contactPage.enterName("Rahul Patil");
        contactPage.enterEmail("rahul.patil@example.com");
        contactPage.enterPhone("9876543210");
        sleep(1000);

        Assert.assertEquals(contactPage.getNameValue(), "Rahul Patil");
        Assert.assertEquals(contactPage.getEmailValue(), "rahul.patil@example.com");

        contactPage.clickSubmit();
        Assert.assertTrue(
                contactPage.getSuccessMessageText().contains("Free Trial Day Pass"),
                "Success text should mention the Free Trial Day Pass."
        );
        sleep(1500);
    }
}
