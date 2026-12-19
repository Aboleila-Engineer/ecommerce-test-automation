package com.ecommerce.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.ecommerce.utils.BaseTest;




public class LoginTest   extends BaseTest {
	
	
	@Test
	void loginWithValidCredentials() {
		login(System.getenv("TEST_EMAIL"), System.getenv("TEST_PASSWORD"));
	    WebElement logout = driver.findElement(By.cssSelector("a[href='/logout']"));
	    assertEquals("Logout", logout.getText());
	}
	
	
	
	

@Test
void loginWithInvalidCredentials() {
    login("wrong@test.com", "wrongpass");
    WebElement error = driver.findElement(By.xpath("//p[contains(text(),'incorrect')]"));
    assertEquals("Your email or password is incorrect!", error.getText());
}
	
	
	
	
@Test
void logoutAfterLogin() {
    login(System.getenv("TEST_EMAIL"), System.getenv("TEST_PASSWORD"));
    driver.findElement(By.cssSelector("a[href='/logout']")).click();
    assertTrue(driver.getCurrentUrl().contains("/login"));
}


	
@Test
void loginWithWrongEmail() {
    login("sfjkdj@gmail.com", System.getenv("TEST_PASSWORD"));
    WebElement error = driver.findElement(By.xpath("//p[contains(text(),'incorrect')]"));
    assertEquals("Your email or password is incorrect!", error.getText());
}

    //الايميل غلط والباسورد صح 




@Test
void loginWithWrongPassword() {
    login(System.getenv("TEST_EMAIL"), "658465465");
    WebElement error = driver.findElement(By.xpath("//p[contains(text(),'incorrect')]"));
    assertEquals("Your email or password is incorrect!", error.getText());
}
	
	//الايميل صح والباسورد غلط 
	
	
	
	
	
@Test
void loginWithEmptyFields() {
    driver.get("https://automationexercise.com/login");
    driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();
    assertTrue(driver.getCurrentUrl().contains("/login"));
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
