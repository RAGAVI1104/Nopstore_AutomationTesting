package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage extends BasePage {

    private By wishlistLink = By.className("ico-wishlist");
    private By productName = By.cssSelector(".product-name");
    private By removeCheckbox = By.name("removefromcart");
    private By updateWishlistButton = By.name("updatecart");
    private By emptyWishlistMessage = By.className("no-data");
    private By addToCartCheckbox = By.name("addtocart");
    private By addToCartButton = By.name("addtocartbutton");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public void openWishlist() {
        click(wishlistLink);
    }

    public boolean isProductDisplayedInWishlist() {
        return isDisplayed(productName);
    }

    public void removeProductFromWishlist() {
        click(removeCheckbox);
        click(updateWishlistButton);
    }

    public boolean isWishlistEmpty() {
        return isDisplayed(emptyWishlistMessage);
    }

    public void addWishlistProductToCart() {
        click(addToCartCheckbox);
        click(addToCartButton);
    }
}