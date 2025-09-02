package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class WebElementsMethods {

	public static void main(String[] args) {

		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		
		//getText()
		WebElement ele = driver.findElement(By.xpath("//a[@title=\"Login\"]"));
		//System.out.println(ele.getText());
		
		
		//getAttribute()
		//System.out.println(ele.getAttribute("href"));
		
		//getLocation
		//Point loc = ele.getLocation();
		//int x = loc.getX();
		//int y = loc.getY();
		//System.out.println(x+" x-axis "+y+" y-axis");
		
		//getRect()
		//Rectangle rect = ele.getRect();
		//double height = rect.getHeight();
		//double width = rect.getWidth();
		//System.out.println("Height is : " + height + " Width is : " + width);
		
		//getgetTagName()
		//System.out.println(ele.getTagName());
		
		//getSize()
		System.out.println(ele.getSize());
		
		
		
		
		driver.quit();
	}

}
