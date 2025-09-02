package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class ScrollByElementLocation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		WebElement ele = driver.findElement(By.xpath("(//h2[@class='card-title'])[4]"));
		Point loc = ele.getLocation();
		int x = loc.getX();
		int y = loc.getY();
		Thread.sleep(2000);
		jse.executeScript("window.scrollBy("+x+","+y+")");

	}

}
