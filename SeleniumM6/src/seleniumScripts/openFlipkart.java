package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class openFlipkart {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		driver.findElement(By.xpath("//input[@class=\"Pke_EE\"]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		driver.findElement(By.xpath("//div[@data-id=\"MOBHAUHADASAEX2G\"]/div[@class=\"tUxRFH\"]")).click();
		
	}

}
