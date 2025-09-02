package seleniumScripts;

import java.security.cert.CollectionCertStoreParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class WithoutUsingDropdown {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.google.com/?client=safari");
		driver.manage().window().maximize();
		
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class=\"niO4u VDgVie SlP8xc\"])[1]")).click();
		driver.findElement(By.xpath("//textarea[@title=\"Search\"]")).sendKeys("selenium");
		Thread.sleep(2000);
		List<WebElement> ele = driver.findElements(By.xpath("//li//span[text()='selenium']"));
		ArrayList<String> arr = new ArrayList<>();
		for(WebElement e:ele)
		{
			String txt = e.getText();
			arr.add(txt);
			
		}
		if(arr.contains("selenium tutorial"))
		{
			System.out.println("Element is present");
		}
		else
		{
			System.out.println("Element is not present");
		}
		
		Thread.sleep(1000);
		driver.quit();
		
		
		
	
	}

}
