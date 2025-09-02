package seleniumScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydropdown.html");
		
		WebElement dd = driver.findElement(By.id("Dadaboudi"));
		Select s = new Select(dd);
		List<WebElement> options = s.getOptions();
		int count = options.size();
		
		for(WebElement opt:options)
		{
			String txt = opt.getText();
			System.out.println(txt);
		}
		
		Thread.sleep(1000);
		driver.quit();
	}

}
