package com.ecommerce.utils;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://www.automationexercise.com";

    @BeforeEach
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @AfterEach
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void login(String email, String password) {
        driver.get(BASE_URL + "/login");
        driver.findElement(By.cssSelector("input[data-qa=login-email]")).sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa=login-password]")).sendKeys(password);
        driver.findElement(By.cssSelector("button[data-qa=login-button]")).click();
    }
}