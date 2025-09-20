package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InvoicePage extends BasePage {

    @FindBy(css = "div.invoice")
    private WebElement invoiceContainer;

    public InvoicePage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return invoiceContainer.isDisplayed();
    }
}
