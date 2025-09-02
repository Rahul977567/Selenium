package seleniumScripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class Refresh {

	public static void main(String[] args) {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement ele1 = driver.findElement(By.id("email"));	
		ele1.sendKeys("Rahul");
		WebElement ele2 = driver.findElement(By.id("pass"));
		ele2.sendKeys("Rahul@123");	
		driver.navigate().refresh();
		ele1.sendKeys("Anime");
		ele2.sendKeys("Anime@123");
		
		
		
		

		
	}

}
