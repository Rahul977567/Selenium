package TestNG;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class AssertTrueAndAsserFalse {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		Thread.sleep(1000);
		WebElement ele = driver.findElement(By.id("email"));
		boolean t = ele.isDisplayed();
		assertTrue(t);
		//assertFalse(t);		
		
		driver.quit();
	
	
}
}
