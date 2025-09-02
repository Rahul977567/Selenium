package seleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchSafari {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver=new SafariDriver();
		
		
		
		//script to maximize the browser
		driver.manage().window().maximize();
		driver.get("https://www.meesho.com");
				
		//Script to fetch current page title
		System.out.println(driver.getTitle());
				
		//script to fetch current page url
		//System.out.println(driver.getCurrentUrl());
				
		//script to fetch the page source
		//System.out.println(driver.getPageSource());
				
		Thread.sleep(2000);
		driver.quit();
	}

}
