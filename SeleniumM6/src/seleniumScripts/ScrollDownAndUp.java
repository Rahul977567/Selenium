package seleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class ScrollDownAndUp {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		for(int i=0; i<=4; i++)
		{	
			Thread.sleep(2000);
			jse.executeScript("window.scrollBy(0,200)");
		}
		for(int i=0; i<=4; i++)
		{
			Thread.sleep(2000);
			jse.executeScript("window.scrollBy(0,-200)");
		}
	}

}
