package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChrome {
	public static void main(String[] args) throws InterruptedException {
		
		String key = "webdriver.chrome.driver";
		String value = "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver";

;
		
		System.setProperty(key, value);
		
		WebDriver driver = new ChromeDriver();
		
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
		
		WebElement link = driver.findElement(By.tagName("a"));
		link.findElement(By.cssSelector("input[placeholder=\"Email address or phone number\"]"));
}
}
