package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(css = "button.add-to-cart")
    private WebElement addToCartButton;

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return productTitle.getText();
    }

    public void addToCart() {
        addToCartButton.click();
    }
}
