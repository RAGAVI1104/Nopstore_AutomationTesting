package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private By productName = By.cssSelector(".product-name h1");
    private By productPrice = By.cssSelector(".product-price span");
    private By addToCartButton = By.cssSelector("button[id^='add-to-cart-button']");
    private By addToWishlistButton = By.cssSelector("button[id^='add-to-wishlist-button']");
    private By notification = By.cssSelector(".bar-notification.success");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductNameDisplayed() {
        return isDisplayed(productName);
    }

    public boolean isProductPriceDisplayed() {
        return isDisplayed(productPrice);
    }

    public boolean isAddToCartButtonDisplayed() {
        return isDisplayed(addToCartButton);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public void addToWishlist() {
        click(addToWishlistButton);
    }

    public boolean isNotificationDisplayed() {
        return isDisplayed(notification);
    }
}