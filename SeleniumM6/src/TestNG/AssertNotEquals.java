package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;

public class AssertNotEquals {

	public static void main(String[] args) {
		
		String expectedResult = "Facebook";
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		String actualResult = driver.getTitle();
		Assert.assertNotEquals(actualResult, expectedResult);
		
		
		driver.quit();

	}

}
