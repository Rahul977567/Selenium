package TestNG;

import org.testng.annotations.Test;

public class TestCaseExecution extends GenericLaunchAndCloseBrowser
{
	@Test(priority = 1)
	public void fetchUrl()
	{
		System.out.println(driver.getCurrentUrl());
	}
	
	@Test(priority = 2)
	public void fetchTitle()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test(priority = 3)
	public void fetchSc()
	{
		System.out.println(driver.getPageSource());
	}
}
