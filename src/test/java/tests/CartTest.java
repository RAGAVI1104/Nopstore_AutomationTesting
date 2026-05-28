package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;
import utilities.ConfigReader;

public class CartTest extends BaseTest {

    public void addProductToCart() {
        HomePage home = new HomePage(driver);
        home.searchProduct(ConfigReader.getProperty("searchProduct"));

        SearchPage search = new SearchPage(driver);
        search.openFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.addToCart();
    }

    @Test(priority = 1)
    public void verifyCartNotificationTest() {
        try {
            addProductToCart();

            ProductPage product = new ProductPage(driver);

            Assert.assertTrue(product.isNotificationDisplayed());

        } catch (Exception e) {
            Assert.fail("Cart notification test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyProductNameAndPriceInCartTest() {
        try {
            addProductToCart();

            CartPage cart = new CartPage(driver);
            cart.openCart();

            Assert.assertTrue(cart.isProductNameDisplayed());
            Assert.assertTrue(cart.isProductPriceDisplayed());

        } catch (Exception e) {
            Assert.fail("Cart product verification failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifySubtotalUpdatesAfterQuantityChangeTest() {
        try {
            addProductToCart();

            CartPage cart = new CartPage(driver);
            cart.openCart();

            String oldSubtotal = cart.getSubtotal();

            cart.updateQuantity("2");

            String newSubtotal = cart.getSubtotal();

            Assert.assertNotEquals(newSubtotal, oldSubtotal);

        } catch (Exception e) {
            Assert.fail("Cart quantity update test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void verifyRemoveItemFromCartTest() {
        try {
            addProductToCart();

            CartPage cart = new CartPage(driver);
            cart.openCart();
            cart.removeProduct();

            Assert.assertTrue(cart.isCartEmpty());

        } catch (Exception e) {
            Assert.fail("Remove cart item test failed: " + e.getMessage());
        }
    }
}