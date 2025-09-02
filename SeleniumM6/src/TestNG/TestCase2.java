package TestNG;

import org.testng.annotations.Test;

public class TestCase2 extends GenericLaunchAndCloseBrowser
{
	
	@Test
	public void LoginFacebook()
	{
		LoginPage lp = new LoginPage(driver);
		lp.enterUsn();
		lp.enterPwd();
		lp.clickLogin();
	}
	
}
