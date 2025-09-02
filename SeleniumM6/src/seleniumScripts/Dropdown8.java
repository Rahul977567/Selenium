package seleniumScripts;

import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public abstract class Dropdown8 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://en-gb.facebook.com/r.php?entry_point=login");
		
		WebElement dd = driver.findElement(By.id("month"));
		Select s = new Select(dd);
		List<WebElement> options = s.getOptions();
		TreeSet<String> tr = new TreeSet<>(Collections.reverseOrder());
		for(WebElement opt:options)
		{
			String txt = opt.getText();
			tr.add(txt);
			
		}
		
		for(String ss:tr)
		{
			System.out.println(ss);
		}
		
		Thread.sleep(1000);
		driver.quit();
	}

}
