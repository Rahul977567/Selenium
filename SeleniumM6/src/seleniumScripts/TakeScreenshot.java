//Take screenshot of entire page
package seleniumScripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;

public class TakeScreenshot {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.apple.com/in/");
		driver.manage().window().maximize();
		
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
	
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("/Users/rahul/Downloads/Screenshot");
		FileHandler.copy(temp, perm);
		
		driver.quit();
	}
}