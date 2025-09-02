package seleniumScripts;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class DD9 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com/r.php?entry_point=login");
		
		WebElement dd = driver.findElement(By.id("month"));
		Select s = new Select(dd);
		List<WebElement> options = s.getOptions();
		ArrayList<String> arr = new ArrayList<String>();
		
		for(WebElement opt:options)
		{
			String txt = opt.getText();
			arr.add(txt);
			
		}
		
		System.out.println(arr.contains("Aug"));
		
		Thread.sleep(1000);
		driver.quit();
	}

}
