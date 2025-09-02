package TestNG;

import org.testng.annotations.Test;

public class ExampleTestNG 
{
	@Test(priority = 0, invocationCount = 2, timeOut = 2100, enabled = true) //priority is used to prioritize the order of execution
	public void sanity() throws InterruptedException
	{
		Thread.sleep(2000);
		System.out.println("sanity");
	}
	
	@Test(priority = 1, dependsOnMethods = "sanity", invocationCount = 2, enabled = false)//dependsOnMethods is used to create 
	public void functional()						//dependency between 2 or more test methods
	{
		System.out.println("functional");
	}
	
	@Test(priority = 2, invocationCount = 2, enabled = true)//if enabled value is true then the block will execute
	public void regression()								//if enabled value is false then block will be skipped
	{
		System.out.println("regression");
	}
	
	
}
