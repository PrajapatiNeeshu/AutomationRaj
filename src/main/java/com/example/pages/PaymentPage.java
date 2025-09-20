package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

    @FindBy(id = "cardNumber")
    private WebElement cardNumberInput;

    @FindBy(id = "expiry")
    private WebElement expiryInput;

    @FindBy(id = "cvv")
    private WebElement cvvInput;

    @FindBy(css = "button.pay")
    private WebElement payButton;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public void pay(String card, String expiry, String cvv) {
        cardNumberInput.clear();
        cardNumberInput.sendKeys(card);
        expiryInput.clear();
        expiryInput.sendKeys(expiry);
        cvvInput.clear();
        cvvInput.sendKeys(cvv);
        payButton.click();
    }
}
