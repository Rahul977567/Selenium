package popups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class FetchTitleCloseOnlyChild {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/newTab?sublist=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='view more'])[1]")).click();
		Set<String> wins = driver.getWindowHandles();
		String p_Bro = driver.getWindowHandle();
		for(String win:wins)
		{
			driver.switchTo().window(win);
			String title = driver.getTitle();
			System.out.println(title);
			if(!win.equals(p_Bro))
			{
				driver.close();
			}
		}
	}
}


