package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By registerLink = By.className("ico-register");
    private By loginLink = By.className("ico-login");
    private By logoutLink = By.className("ico-logout");
    private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("button.search-box-button");
    private By computersCategory = By.linkText("Computers");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickRegister() {
        click(registerLink);
    }

    public void clickLogin() {
        click(loginLink);
    }

    public void logout() {
        click(logoutLink);
    }

    public boolean isLogoutVisible() {
        return isDisplayed(logoutLink);
    }

    public boolean isRegisterVisible() {
        return isDisplayed(registerLink);
    }

    public void searchProduct(String productName) {
        type(searchBox, productName);
        click(searchButton);
    }

    public void openComputersCategory() {
        click(computersCategory);
    }
}