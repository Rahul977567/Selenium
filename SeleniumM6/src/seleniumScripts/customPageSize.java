package seleniumScripts;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class customPageSize {

	public static void main(String[] args) {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		
		Dimension d = new Dimension(300,400);
		driver.manage().window().setSize(d);
		
		driver.quit();
	}

}


