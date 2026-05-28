package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {

    private By productItems = By.cssSelector(".product-item");
    private By noResultMessage = By.cssSelector(".no-result");
    private By firstProduct = By.cssSelector(".product-title a");
    private By categoryProducts = By.cssSelector(".product-grid .product-item");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean areSearchResultsDisplayed() {
        return isDisplayed(productItems);
    }

    public boolean isNoResultMessageDisplayed() {
        return isDisplayed(noResultMessage);
    }

    public void openFirstProduct() {
        click(firstProduct);
    }

    public boolean areCategoryProductsDisplayed() {
        return isDisplayed(categoryProducts);
    }
}