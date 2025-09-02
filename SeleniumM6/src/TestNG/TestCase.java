package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase extends ParallelExecution
{

	@Test
	public void test()
	{
		driver.findElement(By.id("email")).sendKeys("Admin");
		driver.findElement(By.id("pass")).sendKeys("Admin@123");
	}
}
