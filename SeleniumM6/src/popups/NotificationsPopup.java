package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NotificationsPopup {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		System.setProperty("webdriver.chrome.driver", "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		WebElement notifications = driver.findElement(By.id("browNotButton"));
		Thread.sleep(2000);
		notifications.click();
		
	}

}
