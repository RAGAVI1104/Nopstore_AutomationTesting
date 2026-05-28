package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class FormValidationTest extends BaseTest {

    @Test(priority = 1)
    public void verifyEmptyRegistrationFormValidationTest() {
        try {
            HomePage home = new HomePage(driver);
            home.clickRegister();

            RegisterPage register = new RegisterPage(driver);
            register.submitEmptyForm();

            Assert.assertTrue(register.isFirstNameErrorDisplayed());
            Assert.assertTrue(register.isEmailErrorDisplayed());

        } catch (Exception e) {
            Assert.fail("Empty registration validation test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyDuplicateEmailValidationTest() {
        try {
            String email = "duplicate" + System.currentTimeMillis() + "@test.com";

            HomePage home = new HomePage(driver);
            home.clickRegister();

            RegisterPage register = new RegisterPage(driver);
            register.registerUser("Ragavi", "Test", email, "Test@12345");

            driver.get("https://demo.nopcommerce.com/register");

            RegisterPage secondRegister = new RegisterPage(driver);
            secondRegister.registerUser("Ragavi", "Test", email, "Test@12345");

            Assert.assertTrue(secondRegister.getDuplicateEmailError().contains("already exists"));

        } catch (Exception e) {
            Assert.fail("Duplicate email validation test failed: " + e.getMessage());
        }
    }
}