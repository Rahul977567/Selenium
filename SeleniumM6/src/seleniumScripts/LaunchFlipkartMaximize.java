package seleniumScripts;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LaunchFlipkartMaximize {
	public static void main(String[] args) throws InterruptedException {
		
		String key = "webdriver.chrome.driver";
		String value = "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver";
		
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		//script to maximize the browser
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		//Script to fetch current page title
		System.out.println(driver.getTitle());
		
		//script to fetch current page url
		System.out.println(driver.getCurrentUrl());
		
		//script to fetch the page source
		System.out.println(driver.getPageSource());
		
		//Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
	}
}
