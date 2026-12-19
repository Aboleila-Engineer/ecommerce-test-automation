package com.ecommerce.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ecommerce.utils.BaseTest;

public class PaymentTest extends BaseTest {

    private static final String EMAIL = "ryad.test.2026@example.com";
    private static final String PASSWORD = "12345678";

    private static final By CARD_NAME = By.name("name_on_card");
    private static final By CARD_NUMBER = By.name("card_number");
    private static final By CARD_CVC = By.name("cvc");
    private static final By CARD_MONTH = By.name("expiry_month");
    private static final By CARD_YEAR = By.name("expiry_year");
    private static final By PAY_BUTTON = By.cssSelector("[data-qa='pay-button']");
    private static final By ORDER_PLACED = By.cssSelector("[data-qa='order-placed']");

    @Test
    public void testPaymentWithValidData() {
        goToPaymentPage();

        waitForVisible(CARD_NAME).sendKeys("Test User");
        driver.findElement(CARD_NUMBER).sendKeys("4111111111111111");
        driver.findElement(CARD_CVC).sendKeys("123");
        driver.findElement(CARD_MONTH).sendKeys("12");
        driver.findElement(CARD_YEAR).sendKeys("2030");
        jsClick(PAY_BUTTON);

        WebElement message = waitForVisible(ORDER_PLACED);
        assertTrue(message.getText().toLowerCase().contains("order placed"));
    }

    @Test
    public void testPaymentWithEmptyFields() {
        goToPaymentPage();

        jsClick(PAY_BUTTON);

        assertTrue(driver.getCurrentUrl().contains("/payment"));
        assertTrue(driver.findElements(ORDER_PLACED).isEmpty());
    }

    @Test
    public void testPaymentWithoutCvc() {
        goToPaymentPage();

        waitForVisible(CARD_NAME).sendKeys("Test User");
        driver.findElement(CARD_NUMBER).sendKeys("4111111111111111");
        driver.findElement(CARD_MONTH).sendKeys("12");
        driver.findElement(CARD_YEAR).sendKeys("2030");
        jsClick(PAY_BUTTON);

        assertTrue(driver.getCurrentUrl().contains("/payment"));
        assertTrue(driver.findElements(ORDER_PLACED).isEmpty());
    }


    private void goToPaymentPage() {
        login(EMAIL, PASSWORD);
        
        waitForVisible(By.xpath("//a[@href='/logout']"));

        driver.get(BASE_URL + "/product_details/1");
        jsClick(By.cssSelector("button.cart"));
        jsClick(By.cssSelector("#cartModal a[href='/view_cart']"));
        jsClick(By.className("check_out"));
        jsClick(By.cssSelector("a[href='/payment']"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/payment"));
    }

    private WebElement waitForVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    
    private void jsClick(By locator) {
        WebElement element = waitForVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
