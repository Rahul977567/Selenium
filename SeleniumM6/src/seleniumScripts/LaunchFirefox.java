package seleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchFirefox {

	public static void main(String[] args) {
		
		String key = "webdriver.gecko.driver";
		String value = "/Users/rahul/Downloads/geckodriver";
		
		System.setProperty(key, value);
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.facebook.com/");

	}

}
