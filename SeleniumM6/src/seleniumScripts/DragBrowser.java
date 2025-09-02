package seleniumScripts;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DragBrowser {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		
		Point p = new Point(200,300);
		driver.manage().window().setPosition(p);
	}

}
