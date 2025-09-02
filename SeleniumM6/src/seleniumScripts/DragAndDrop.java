package seleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new SafariDriver();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement ele2 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement ele3 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement ele4 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		WebElement dest1 = driver.findElement(By.xpath("//section[@class=\"w-[50%] flex flex-col gap-4 shadow-md rounded-md\"]/div[1]"));
		WebElement dest2 = driver.findElement(By.xpath("//section[@class=\"w-[50%] flex flex-col gap-4 shadow-md rounded-md\"]/div[2]"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(ele1, dest1).perform();
		Thread.sleep(2000);
		act.dragAndDrop(ele2, dest1).perform();
		Thread.sleep(2000);
		act.dragAndDrop(ele3, dest2).perform();
		Thread.sleep(2000);
		act.dragAndDrop(ele4, dest2).perform();
		
		Thread.sleep(2000);
		driver.quit();



	
	}

}
