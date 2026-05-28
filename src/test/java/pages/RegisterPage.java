package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private By genderMale = By.id("gender-male");
    private By firstName = By.id("FirstName");
    private By lastName = By.id("LastName");
    private By email = By.id("Email");
    private By password = By.id("Password");
    private By confirmPassword = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");
    private By successMessage = By.className("result");
    private By firstNameError = By.id("FirstName-error");
    private By emailError = By.id("Email-error");
    private By duplicateEmailError = By.className("message-error");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String fName, String lName, String mail, String pass) {
        click(genderMale);
        type(firstName, fName);
        type(lastName, lName);
        type(email, mail);
        type(password, pass);
        type(confirmPassword, pass);
        click(registerButton);
    }

    public void submitEmptyForm() {
        click(registerButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public boolean isFirstNameErrorDisplayed() {
        return isDisplayed(firstNameError);
    }

    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError);
    }

    public String getDuplicateEmailError() {
        return getText(duplicateEmailError);
    }
}