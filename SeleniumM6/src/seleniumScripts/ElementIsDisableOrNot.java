package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class ElementIsDisableOrNot {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydisable.html");
		WebElement element = driver.findElement(By.tagName("input"));
		
		
		System.out.println(element.isDisplayed());
		System.out.println(element.isEnabled());
	}

}
