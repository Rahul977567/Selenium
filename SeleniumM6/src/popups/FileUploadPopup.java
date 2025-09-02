package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class FileUploadPopup {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement fileUp = driver.findElement(By.id("resume"));
		fileUp.sendKeys("/Users/rahul/Downloads/Book// 5.xlsx");
		
	}

}
