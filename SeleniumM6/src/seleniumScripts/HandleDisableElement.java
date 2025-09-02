package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class HandleDisableElement {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydisable.html");
		
		WebElement ele = driver.findElement(By.xpath("//input[@id = 'I1']"));
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Thread.sleep(2000);
		jse.executeScript("arguments[0].value = 'Admin'", ele);
		
		Thread.sleep(2000);
		driver.quit();

	}

}
