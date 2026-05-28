package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private By cartLink = By.className("ico-cart");
    private By productName = By.cssSelector(".product-name");
    private By productPrice = By.cssSelector(".product-unit-price");
    private By quantityBox = By.cssSelector(".qty-input");
    private By updateCartButton = By.id("updatecart");
    private By subtotal = By.cssSelector(".product-subtotal");
    private By removeCheckbox = By.name("removefromcart");
    private By emptyCartMessage = By.className("no-data");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        click(cartLink);
    }

    public boolean isProductNameDisplayed() {
        return isDisplayed(productName);
    }

    public boolean isProductPriceDisplayed() {
        return isDisplayed(productPrice);
    }

    public String getSubtotal() {
        return getText(subtotal);
    }

    public void updateQuantity(String qty) {
        type(quantityBox, qty);
        click(updateCartButton);
    }

    public void removeProduct() {
        click(removeCheckbox);
        click(updateCartButton);
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage);
    }
}