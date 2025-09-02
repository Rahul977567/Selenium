package seleniumScripts;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;

public class DefectScreenshot {

	public static void main(String[] args) throws IOException {
		
		
		Date d = new Date();
		String newd = d.toString().replace(":", "_");
		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./Defect/"+newd+"D1.png");
		FileHandler.copy(temp, perm);

		driver.quit();
		
		
	}

}
