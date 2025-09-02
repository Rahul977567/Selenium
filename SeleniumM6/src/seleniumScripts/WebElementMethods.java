package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		
		WebElement element = driver.findElement(By.id("email"));
		element.sendKeys("Rahul");
		Thread.sleep(2000);
		//clear
		element.clear();
		
		
		
		
		
	}

}
