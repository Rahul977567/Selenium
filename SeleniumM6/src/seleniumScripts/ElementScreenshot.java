package seleniumScripts;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import javax.xml.crypto.Data;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;

public class ElementScreenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		Date d = new Date();
		String newd = d.toString().replace(":", "_");
		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement ele = driver.findElement(By.xpath("//button[@id=\"u_0_5_8/\"]"));
		File temp = ele.getScreenshotAs(OutputType.FILE);
		File perm = new File("./Defect/"+newd+"D1.png");
		FileHandler.copy(temp, perm);
		
		driver.quit();
	}

}
