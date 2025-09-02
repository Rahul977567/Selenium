package seleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class HandleDisableElement2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("file:///Users/rahul/Downloads/Hello_subline/dummydisable.html");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("document.getElementById('I1').value = 'Admin'");
		Thread.sleep(2000);
		jse.executeScript("document.getElementById('I1').value = ''");
		
		Thread.sleep(1000);
		driver.quit();

	}

}
