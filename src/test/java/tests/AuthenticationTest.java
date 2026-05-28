package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
import utilities.ConfigReader;

public class AuthenticationTest extends BaseTest {

    public static String registeredEmail;

    @Test(priority = 1)
    public void verifySuccessfulRegistrationTest() {
        try {
            registeredEmail = "ragavi" + System.currentTimeMillis() + "@test.com";

            HomePage home = new HomePage(driver);
            home.clickRegister();

            RegisterPage register = new RegisterPage(driver);
            register.registerUser(
                    ConfigReader.getProperty("firstName"),
                    ConfigReader.getProperty("lastName"),
                    registeredEmail,
                    ConfigReader.getProperty("password")
            );

            Assert.assertTrue(register.getSuccessMessage().contains("completed"));

        } catch (Exception e) {
            Assert.fail("Registration test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifySuccessfulLoginTest() {
        try {
            HomePage home = new HomePage(driver);
            home.clickLogin();

            LoginPage login = new LoginPage(driver);
            login.login(registeredEmail, ConfigReader.getProperty("password"));

            Assert.assertTrue(home.isLogoutVisible());

        } catch (Exception e) {
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifyLoginFailureWithWrongPasswordTest() {
        try {
            HomePage home = new HomePage(driver);
            home.clickLogin();

            LoginPage login = new LoginPage(driver);
            login.login(registeredEmail, ConfigReader.getProperty("wrongPassword"));

            Assert.assertTrue(login.getLoginErrorMessage().contains("Login was unsuccessful"));

        } catch (Exception e) {
            Assert.fail("Invalid login test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void verifyLogoutRedirectsHomePageTest() {
        try {
            HomePage home = new HomePage(driver);
            home.clickLogin();

            LoginPage login = new LoginPage(driver);
            login.login(registeredEmail, ConfigReader.getProperty("password"));

            home.logout();

            Assert.assertTrue(home.isRegisterVisible());

        } catch (Exception e) {
            Assert.fail("Logout test failed: " + e.getMessage());
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {registeredEmail, ConfigReader.getProperty("password")},
                {registeredEmail, ConfigReader.getProperty("wrongPassword")}
        };
    }
}