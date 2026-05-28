package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By email = By.id("Email");
    private By password = By.id("Password");
    private By loginButton = By.cssSelector("button.login-button");
    private By loginError = By.className("message-error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String mail, String pass) {
        type(email, mail);
        type(password, pass);
        click(loginButton);
    }

    public String getLoginErrorMessage() {
        return getText(loginError);
    }
}