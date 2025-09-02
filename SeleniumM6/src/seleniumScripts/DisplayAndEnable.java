package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class DisplayAndEnable {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		WebElement element = driver.findElement(By.id("email"));
		
		System.out.println(element.isDisplayed());
		System.out.println(element.isEnabled());
		
		
	}

}
