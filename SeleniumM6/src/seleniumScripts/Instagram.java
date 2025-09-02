package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Instagram {

	public static void main(String[] args) throws InterruptedException {

		String key = "webdriver.chrome.driver";
		String value = "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver";
		
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		Thread.sleep(15000);
		WebElement usn = driver.findElement(By.name("username"));
		usn.sendKeys("d.e_a_d.l_o_x");
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("Rahul@80167");
		WebElement login = driver.findElement(By.xpath("//button[@class=\" _aswp _aswr _aswu _asw_ _asx2\"]"));
		login.click();
		Thread.sleep(10000);
		WebElement search = driver.findElement(By.xpath("//input[@placeholder=\"Search\"]"));
		search.sendKeys("Narendra");

	}

}
