package seleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Navigation {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.navigate().to("https://www.flipkart.com");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.amazon.in");
		driver.navigate().back();
		driver.navigate().forward();
		
		driver.quit();
		
		
		
	}

}
