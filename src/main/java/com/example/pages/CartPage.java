package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "button.checkout")
    private WebElement checkoutButton;

    @FindBy(css = "div.cart-item")
    private WebElement cartItem;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasItems() {
        return cartItem != null && cartItem.isDisplayed();
    }

    public void proceedToCheckout() {
        checkoutButton.click();
    }
    public String getPageTitle() {
        return driver.getTitle();
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
}
