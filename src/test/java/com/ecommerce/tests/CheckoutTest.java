
package com.ecommerce.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ecommerce.utils.BaseTest;

public class CheckoutTest extends BaseTest {

    @BeforeEach
    void loginFirst() {
        login(System.getenv("TEST_EMAIL"), System.getenv("TEST_PASSWORD"));
        System.out.println("AFTER LOGIN URL=" + driver.getCurrentUrl());
    }

    @Test
    void checkoutPageOpens() {
        addProductToCart();
        goToCheckout();
        assertTrue(driver.getCurrentUrl().contains("/checkout"));
    }

    @Test
    void deliveryAddressIsShown() {
        addProductToCart();
        goToCheckout();
        assertTrue(driver.findElement(By.id("address_delivery")).isDisplayed());
    }

    @Test
    void orderSummaryIsShown() {
        addProductToCart();
        goToCheckout();
        assertTrue(driver.findElement(By.id("cart_info")).isDisplayed());
    }
    
    
    
    @Test
    void placeOrderGoesToPayment() {
        addProductToCart();
        goToCheckout();
        WebElement placeOrder = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.linkText("Place Order")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/payment"));
    }
    
    
    
    

    private void addProductToCart() {
        driver.get("https://automationexercise.com/products");
        driver.findElement(By.cssSelector("a[href='/product_details/1']")).click();
        driver.findElement(By.cssSelector("button.cart")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#cartModal")));
    }

    private void goToCheckout() {
        driver.get("https://automationexercise.com/checkout");
    }
}
