package TestNG;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class AssertFail {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		Thread.sleep(1000);
		WebElement ele = driver.findElement(By.id("email"));
		ele.sendKeys("Rahul");			
		driver.quit();
		fail();
		
	}

}
