package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydropdown.html");
		
		WebElement dd = driver.findElement(By.id("Dadaboudi"));
		Select s = new Select(dd);
		
		s.selectByIndex(0);
		Thread.sleep(1000);
		s.selectByValue("3");
		Thread.sleep(1000);
		s.selectByVisibleText("Kabab");
		Thread.sleep(1000);
		s.deselectAll();
		Thread.sleep(1000);
		
		driver.quit();
	}

}
