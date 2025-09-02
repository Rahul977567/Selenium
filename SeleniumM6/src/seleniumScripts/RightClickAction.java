package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;

public class RightClickAction {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		
		WebElement ele = driver.findElement(By.xpath("//span[text()='TVs & Appliances']"));
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();
		
		Thread.sleep(1000);
		driver.quit();
		
	}

}
