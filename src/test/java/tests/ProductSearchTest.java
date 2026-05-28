package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchPage;
import utilities.ConfigReader;

public class ProductSearchTest extends BaseTest {

    @Test(priority = 1)
    public void verifyProductSearchResultsTest() {
        try {
            HomePage home = new HomePage(driver);
            home.searchProduct(ConfigReader.getProperty("searchProduct"));

            SearchPage search = new SearchPage(driver);

            Assert.assertTrue(search.areSearchResultsDisplayed());

        } catch (Exception e) {
            Assert.fail("Product search test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void verifyCategoryProductsListedTest() {
        try {
            HomePage home = new HomePage(driver);
            home.openComputersCategory();

            SearchPage search = new SearchPage(driver);

            Assert.assertTrue(search.areCategoryProductsDisplayed());

        } catch (Exception e) {
            Assert.fail("Category browse test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void verifyProductDetailPageTest() {
        try {
            HomePage home = new HomePage(driver);
            home.searchProduct(ConfigReader.getProperty("searchProduct"));

            SearchPage search = new SearchPage(driver);
            search.openFirstProduct();

            ProductPage product = new ProductPage(driver);

            Assert.assertTrue(product.isProductNameDisplayed());
            Assert.assertTrue(product.isProductPriceDisplayed());
            Assert.assertTrue(product.isAddToCartButtonDisplayed());

        } catch (Exception e) {
            Assert.fail("Product detail test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void verifyNoSearchResultMessageTest() {
        try {
            HomePage home = new HomePage(driver);
            home.searchProduct(ConfigReader.getProperty("noResultProduct"));

            SearchPage search = new SearchPage(driver);

            Assert.assertTrue(search.isNoResultMessageDisplayed());

        } catch (Exception e) {
            Assert.fail("No result search test failed: " + e.getMessage());
        }
    }
}