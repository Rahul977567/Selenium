package seleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessBrowser {

	public static void main(String[] args) {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--headless");
		System.setProperty("webdriver.chrome.driver", "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.instagram.com");
		driver.manage().window().maximize();
		System.out.println("Test");
		driver.quit();
	}

}
