package seleniumScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class FetchTextFromLinks {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		List<WebElement> eles = driver.findElements(By.xpath("//a"));
		int count = eles.size();
		for(int i=0; i<count; i++)
		{
			WebElement ele = eles.get(i);
			System.out.println(ele.getText());
		}
		
		driver.quit();
	}

}
