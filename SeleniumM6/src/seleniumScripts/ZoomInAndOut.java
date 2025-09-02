package seleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class ZoomInAndOut {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();

		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Thread.sleep(2000);
		jse.executeScript("document.body.style.zoom = '150%'");
		Thread.sleep(2000);
		jse.executeScript("document.body.style.zoom = '100%'");

	}

}
