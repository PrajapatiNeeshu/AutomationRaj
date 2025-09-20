package com.example.tests;

import com.example.pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ECommerceE2ETest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void endToEndPurchaseFlow() {
        driver.get("https://example.com");

        LoginPage login = new LoginPage(driver);
        login.enterUsername("testuser");
        login.enterPassword("password");
        login.clickLogin();

        ProductSearchPage search = new ProductSearchPage(driver);
        search.search("laptop");
        search.openFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.addToCart();

        CartPage cart = new CartPage(driver);
        assertTrue(cart.hasItems());
        cart.proceedToCheckout();

        AddressPage address = new AddressPage(driver);
        address.fillAddress("123 Main St", "Metropolis", "12345");

        PaymentPage payment = new PaymentPage(driver);
        payment.pay("4111111111111111", "12/25", "123");

        OrderConfirmationPage conf = new OrderConfirmationPage(driver);
        String orderNo = conf.getOrderNumber();
        assertTrue(orderNo != null && !orderNo.isEmpty());

        conf.clickPrintInvoice();

        InvoicePage invoice = new InvoicePage(driver);
        assertTrue(invoice.isDisplayed());
    }
}
