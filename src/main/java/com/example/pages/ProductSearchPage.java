package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductSearchPage extends BasePage {

    @FindBy(name = "q")
    private WebElement searchInput;

    @FindBy(css = "button.search")
    private WebElement searchButton;

    @FindBy(css = "div.product-item")
    private List<WebElement> productItems;

    public ProductSearchPage(WebDriver driver) {
        super(driver);
    }

    public void search(String query) {
        searchInput.clear();
        searchInput.sendKeys(query);
        searchButton.click();
    }

    public void openFirstProduct() {
        if (!productItems.isEmpty()) {
            productItems.get(0).click();
        }
    }
}
