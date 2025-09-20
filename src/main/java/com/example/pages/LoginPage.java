package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button.login")
    private WebElement loginButton;

    @FindBy(css = "div.error")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String u) {
        usernameInput.clear();
        usernameInput.sendKeys(u);
    }

    public void enterPassword(String p) {
        passwordInput.clear();
        passwordInput.sendKeys(p);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getError() {
        return errorMessage.getText();
    }
}
