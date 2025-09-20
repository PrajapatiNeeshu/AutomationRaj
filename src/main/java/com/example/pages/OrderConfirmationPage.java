package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderConfirmationPage extends BasePage {

    @FindBy(css = "div.order-number")
    private WebElement orderNumber;

    @FindBy(css = "a.print-invoice")
    private WebElement printInvoiceLink;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getOrderNumber() {
        return orderNumber.getText();
    }

    public void clickPrintInvoice() {
        printInvoiceLink.click();
    }
}
