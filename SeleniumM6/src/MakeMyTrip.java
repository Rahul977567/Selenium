import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class MakeMyTrip {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.makemytrip.com");
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
		driver.findElement(By.xpath("//p[@data-cy=\"departureDay\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//p[text()='26'])[1]")).click();
		
		Thread.sleep(1000);
		driver.quit();
	}

}
