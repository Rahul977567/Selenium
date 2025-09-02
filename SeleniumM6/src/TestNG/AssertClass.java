package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;

public class AssertClass {

	public static void main(String[] args) {

		String expectedResult = "Facebook – log in or sign up";
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		String actualResult = driver.getTitle();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		
		
		driver.quit();
	}
	

}
