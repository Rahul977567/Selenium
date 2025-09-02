package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class TagNameLocator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		
		driver.manage().window().maximize();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/facebook.html");
		
		WebElement link = driver.findElement(By.tagName("a"));
		Thread.sleep(2000);
		link.click();
		Thread.sleep(5000);
		driver.quit();
		
		
	}

}
