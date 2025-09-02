package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class searchWatch {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		driver.findElement(By.xpath("//input[@title=\"Search for Products, Brands and More\"]")).sendKeys("watch");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@title=\"Wrist Watches\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Titan']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Strap Material']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Leather']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@title=\"Gents Classique Sm Analog Watch  - For Men 1823SL07\"]")).click();
		
		
	}

}
