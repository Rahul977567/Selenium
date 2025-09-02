package TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class ParallelExecution {
	
	public WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void setUp(String browser)
	{
		switch(browser) {	
		case "Safari" : driver = new SafariDriver();break;
		case "Chrome" : System.setProperty("webdriver.chrome.driver", "/Users/rahul/Downloads/chromedriver-mac-arm64/chromedriver");
						driver = new ChromeDriver();break;
		case "Edge"   : System.setProperty("webdriver.edge.driver", "/Users/rahul/Downloads/edgedriver_mac64/msedgedriver");
						driver = new ChromeDriver();break; 				
		default : System.out.println("invalid browser");break;
		
	}
		
	driver.get("https://www.facebook.com");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	}
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.close();
	}
}
