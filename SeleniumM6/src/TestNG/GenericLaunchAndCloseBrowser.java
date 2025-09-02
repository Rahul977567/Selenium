package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class GenericLaunchAndCloseBrowser 
{

		WebDriver driver;
		@BeforeMethod
		public void setUp()
		{
			driver = new SafariDriver();
			driver.get("https://facebook.com");
			
		}
		@AfterMethod
		public void tearDown() throws InterruptedException
		{
			Thread.sleep(2000);
			driver.close();
		}
		
	}


