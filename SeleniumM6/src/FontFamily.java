import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class FontFamily {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver =  new SafariDriver();
		driver.get("https://en-gb.facebook.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.name("login"));
		String css = ele.getCssValue("font-family");
		System.out.println(css);
	}

}
