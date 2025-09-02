package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropdown {

	public static void main(String[] args) {
		
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydropdown.html");
		
		WebElement dd = driver.findElement(By.id("Dadaboudi"));
		
		Select s = new Select(dd);
		if(s.isMultiple())
			System.out.println("Multi select dd");
		else
			System.out.println("Single select dd");
	}

}
