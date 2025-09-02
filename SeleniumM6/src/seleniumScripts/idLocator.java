package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class idLocator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		
		driver.manage().window().maximize();
		WebElement usn = driver.findElement(By.id("email"));
		Thread.sleep(1000);
		usn.sendKeys("Admin");
		
		WebElement psw = driver.findElement(By.id("pass"));
		psw.sendKeys("Admin@123");
		
		Thread.sleep(1000);
		driver.findElement(By.name("login")).click();
		driver.findElement(By.partialLinkText(null));
		
		
	}

}
