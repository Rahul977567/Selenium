package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class saveAddressAmazon {

	public static void main(String[] args) {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.amazon.in/?ref_=nav_signin");
		
		driver.findElement(By.xpath("//span[@class=\"nav-line-2 \"]")).click();
		driver.findElement(By.xpath("//span[text()='Edit addresses for orders and gifts']")).click();
		
		driver.findElement(By.xpath("//div[@id=\"ya-myab-plus-address-icon\"]")).click();
		driver.findElement(By.xpath("//a[@id=\"address-ui-widgets-countryCode-dropdown-nativeId_156\"]")).click();


}
}