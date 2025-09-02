package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchMapSafari {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.google.com/maps/@22.5542144,88.3687424,12z?entry=ttu&g_ep=EgoyMDI1MDYzMC4wIKXMDSoASAFQAw%3D%3D");
		
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/maps/@22.5869824,88.3785728,12z?entry=ttu&g_ep=EgoyMDI1MDYzMC4wIKXMDSoASAFQAw%3D%3D");
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[aria-label=\"Directions\"]")).click();
		
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[placeholder=\"Choose starting point, or click on the map...\"]")).sendKeys("Howrah");
		driver.findElement(By.cssSelector("input[aria-label=\"Choose destination, or click on the map...\"]")).sendKeys("qspiderkolkata");
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("span[class=\"ExQYxb reverse google-symbols\"]")).click();
		
		Thread.sleep(2000);
		driver.quit();
	}

}
