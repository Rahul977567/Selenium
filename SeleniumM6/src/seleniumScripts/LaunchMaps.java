package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchMaps {

	public static void main(String[] args) throws InterruptedException {
		
		String key = "webdriver.chrome.driver";
		String value = "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver";
		
		System.setProperty(key, value);
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/maps/@22.5869824,88.3785728,12z?entry=ttu&g_ep=EgoyMDI1MDYzMC4wIKXMDSoASAFQAw%3D%3D");
		
		
		driver.findElement(By.cssSelector("button[aria-label=\"Directions\"]")).click();
		
		
		
		driver.findElement(By.cssSelector("input[placeholder=\"Choose starting point, or click on the map...\"]")).sendKeys("Howrah");
		driver.findElement(By.cssSelector("input[placeholder=\"Choose destination...\"]")).sendKeys("qspiderkolkata");
		
		
		driver.findElement(By.cssSelector("button[data-tooltip=\"Search\"]")).click();
		


	}

}
