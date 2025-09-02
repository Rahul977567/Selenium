package seleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeLaunch {

	public static void main(String[] args) {

		String key = "webdriver.edge.driver";
		String value = "/Users/rahul/Downloads/edgedriver_mac64/msedgedriver";

;
		
		System.setProperty(key, value);
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.facebook.com");
	}

}
