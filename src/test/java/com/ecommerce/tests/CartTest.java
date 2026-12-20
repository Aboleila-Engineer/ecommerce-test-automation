package com.ecommerce.tests;

import com.ecommerce.utils.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {

    @Test
    public void addProductsToCartTest() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        // Open Products page
        driver.findElement(By.cssSelector("a[href='/products']")).click();

        // Verify Products page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".features_items")));

        List<WebElement> products = driver.findElements(
                By.cssSelector(".product-image-wrapper"));

        assertTrue(products.size() >= 2,
                "At least two products should be displayed");

        Actions actions = new Actions(driver);

        // Add first two products to cart
        for (int i = 0; i < 2; i++) {

            WebElement product = products.get(i);

            actions.moveToElement(product).perform();

            WebElement addToCart = product.findElement(
                    By.cssSelector(".productinfo a.add-to-cart"));

            wait.until(ExpectedConditions.elementToBeClickable(
                    addToCart));

            addToCart.click();

            // Wait for confirmation popup
            WebElement continueButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Continue Shopping')]")
                    )
            );

            continueButton.click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.id("cartModal")));
        }

        // Open Cart page
        driver.findElement(By.cssSelector("a[href='/view_cart']")).click();

        // Verify Cart page
        wait.until(ExpectedConditions.urlContains("view_cart"));

        List<WebElement> cartProducts = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector("#cart_info_table tbody tr[id^='product-']")
                )
        );

        // Verify that two products are added
        assertEquals(2, cartProducts.size(),
                "Cart should contain two products");

        // Verify price, quantity and total price
        for (WebElement product : cartProducts) {

            String price = product.findElement(
                    By.cssSelector(".cart_price")).getText();

            String quantity = product.findElement(
                    By.cssSelector(".cart_quantity button")).getText();

            String totalPrice = product.findElement(
                    By.cssSelector(".cart_total_price")).getText();

            assertFalse(price.isEmpty(), "Product price is missing");
            assertEquals("1", quantity, "Quantity should be 1");
            assertFalse(totalPrice.isEmpty(),
                    "Total price is missing");
        }
    }
}
