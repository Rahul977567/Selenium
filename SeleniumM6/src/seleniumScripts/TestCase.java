package seleniumScripts;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class TestCase {

	public static void main(String[] args) throws InterruptedException {
		
		
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		WebElement ele = driver.findElement(By.xpath("//div[@class=\"rhf-sign-in-tooltip-new-customer\"]"));
		Thread.sleep(2000);
		jse.executeScript("arguments[0].scrollIntoView();",ele);
		
		
		
	}

}
