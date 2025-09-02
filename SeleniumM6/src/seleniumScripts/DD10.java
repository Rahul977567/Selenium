package seleniumScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

public class DD10 {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydropdown.html");
		
		WebElement dd = driver.findElement(By.id("Dadaboudi"));
		
		
		Select s = new Select(dd);
		s.selectByIndex(0);
		s.selectByValue("3");
		s.selectByVisibleText("Kabab");
		
		System.out.println(s.getFirstSelectedOption().getText());
		
		driver.quit();
		
		
		
	}

}
