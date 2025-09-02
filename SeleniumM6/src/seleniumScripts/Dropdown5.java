package seleniumScripts;

import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown5 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com/r.php?entry_point=login");
		
		WebElement dd = driver.findElement(By.id("month"));
		Select s = new Select(dd);
		List<WebElement> options = s.getOptions();
		int count = options.size();
		
		for(int i=count-1; i>=0; i--)
		{
			WebElement ele = options.get(i);
			System.out.println(ele.getText());
		}
		
		
		Thread.sleep(1000);
		driver.quit();
		
	}

}
