package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitForElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            throw new RuntimeException("Element not visible: " + locator);
        }
    }

    protected WebElement waitForElementClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            throw new RuntimeException("Element not clickable: " + locator);
        }
    }

    protected void click(By locator) {
        try {
            waitForElementClickable(locator).click();
        } catch (Exception e) {
            throw new RuntimeException("Click failed on element: " + locator);
        }
    }

    protected void type(By locator, String text) {
        try {
            WebElement element = waitForElementVisible(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Typing failed on element: " + locator);
        }
    }

    protected String getText(By locator) {
        try {
            return waitForElementVisible(locator).getText();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get text from: " + locator);
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}