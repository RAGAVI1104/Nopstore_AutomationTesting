package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;
import pages.WishlistPage;
import utilities.ConfigReader;

public class WishlistTest extends BaseTest {

    public void addProductToWishlist() {
        HomePage home = new HomePage(driver);
        home.searchProduct(ConfigReader.getProperty("searchProduct"));

        SearchPage search = new SearchPage(driver);
        search.openFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.addToWishlist();
    }

    @Test(priority = 1)
    public void verifyProductAddedToWishlistTest() {
        try {
            addProductToWishlist();

            WishlistPage wishlist = new WishlistPage(driver);
            wishlist.openWishlist();

            Assert.assertTrue(wishlist.isProductDisplayedInWishlist());

        } catch (Exception e) {
            Assert.fail("Add wishlist test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyRemoveProductFromWishlistTest() {
        try {
            addProductToWishlist();

            WishlistPage wishlist = new WishlistPage(driver);
            wishlist.openWishlist();
            wishlist.removeProductFromWishlist();

            Assert.assertTrue(wishlist.isWishlistEmpty());

        } catch (Exception e) {
            Assert.fail("Remove wishlist test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifyWishlistProductAddedToCartTest() {
        try {
            addProductToWishlist();

            WishlistPage wishlist = new WishlistPage(driver);
            wishlist.openWishlist();
            wishlist.addWishlistProductToCart();

            Assert.assertTrue(driver.getCurrentUrl().contains("cart"));

        } catch (Exception e) {
            Assert.fail("Wishlist to cart test failed: " + e.getMessage());
        }
    }
}