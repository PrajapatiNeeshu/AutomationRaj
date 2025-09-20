package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddressPage extends BasePage {

    @FindBy(id = "addressLine1")
    private WebElement addressLine1;

    @FindBy(id = "city")
    private WebElement city;

    @FindBy(id = "zip")
    private WebElement zip;

    @FindBy(css = "button.save-address")
    private WebElement saveAddressButton;

    public AddressPage(WebDriver driver) {
        super(driver);
    }

    public void fillAddress(String addr, String c, String z) {
        addressLine1.clear();
        addressLine1.sendKeys(addr);
        city.clear();
        city.sendKeys(c);
        zip.clear();
        zip.sendKeys(z);
        saveAddressButton.click();
    }
}
