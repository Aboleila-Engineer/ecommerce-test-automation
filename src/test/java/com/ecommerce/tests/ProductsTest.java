package com.ecommerce.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ecommerce.utils.BaseTest;

public class ProductsTest extends BaseTest {

    private static final String PRODUCTS_URL = BASE_URL + "/products";

    
    private static final By PAGE_TITLE = By.xpath("//h2[@class='title text-center']");
    private static final By PRODUCT_CARDS = By.cssSelector(".features_items .product-image-wrapper");
    private static final By SEARCH_INPUT = By.name("search");
    private static final By SEARCH_BUTTON = By.id("submit_search");

    @Test
    public void testProductsPageOpens() {
        driver.get(PRODUCTS_URL);

        WebElement title = waitForVisible(PAGE_TITLE);

        assertTrue(driver.getCurrentUrl().contains("/products"));
        assertEquals("all products", title.getText().toLowerCase());
        assertFalse(driver.findElements(PRODUCT_CARDS).isEmpty());
    }

    @Test
    public void testSearchExistingProduct() {
        driver.get(PRODUCTS_URL);

        waitForVisible(SEARCH_INPUT).sendKeys("Blue Top");
        jsClick(SEARCH_BUTTON);

        WebElement title = waitForVisible(PAGE_TITLE);
        assertEquals("searched products", title.getText().toLowerCase());

        List<WebElement> results = driver.findElements(PRODUCT_CARDS);
        assertFalse(results.isEmpty());
        assertTrue(results.get(0).getText().toLowerCase().contains("blue top"));
    }

    // TC-PROD-03: negative - search with a name that does not exist (EP invalid class)
    @Test
    public void testSearchNonExistingProduct() {
        driver.get(PRODUCTS_URL);

        waitForVisible(SEARCH_INPUT).sendKeys("xyzabc123");
        jsClick(SEARCH_BUTTON);

        WebElement title = waitForVisible(PAGE_TITLE);
        assertEquals("searched products", title.getText().toLowerCase());
        assertEquals(0, driver.findElements(PRODUCT_CARDS).size());
    }

    @Test
    public void testViewFirstProductDetails() {
        driver.get(PRODUCTS_URL);

        jsClick(By.cssSelector("a[href='/product_details/1']"));

        WebElement name = waitForVisible(By.cssSelector(".product-information h2"));
        assertTrue(driver.getCurrentUrl().contains("/product_details/1"));
        assertFalse(name.getText().isEmpty());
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
