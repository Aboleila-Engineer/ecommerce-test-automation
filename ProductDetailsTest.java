package com.ecommerce.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ecommerce.utils.BaseTest;

public class ProductDetailsTest extends BaseTest {

    private static final By PRODUCT_NAME = By.cssSelector(".product-information h2");
    private static final By PRODUCT_PRICE = By.cssSelector(".product-information span span");
    private static final By QUANTITY = By.cssSelector("#quantity");
    private static final By ADD_TO_CART = By.cssSelector("button.cart");
    private static final By CART_MODAL = By.cssSelector("#cartModal");

    @Test
    void productDetailsPageOpens() {
        driver.get(BASE_URL + "/product_details/1");
        WebElement name = waitForVisible(PRODUCT_NAME);
        assertTrue(driver.getCurrentUrl().contains("/product_details/1"));
        assertEquals("Blue Top", name.getText());
    }

    @Test
    void productShowsPriceAndQuantity() {
        driver.get(BASE_URL + "/product_details/1");
        String price = waitForVisible(PRODUCT_PRICE).getText();
        assertTrue(price.contains("Rs."));
        assertEquals("1", driver.findElement(QUANTITY).getAttribute("value"));
    }

    @Test
    void addToCartShowsConfirmation() {
        driver.get(BASE_URL + "/product_details/1");
        jsClick(ADD_TO_CART);
        WebElement modal = waitForVisible(CART_MODAL);
        assertTrue(modal.getText().contains("Added!"));
    }

    @Test
    void viewCartFromModalOpensCartPage() {
        driver.get(BASE_URL + "/product_details/1");
        jsClick(ADD_TO_CART);
        waitForVisible(CART_MODAL);
        jsClick(By.cssSelector("#cartModal a[href='/view_cart']"));
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("/view_cart"));
    }

    private void jsClick(By locator) {
        WebElement el = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    private WebElement waitForVisible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
