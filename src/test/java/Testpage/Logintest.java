package Testpage;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepage.Baseclass;

public class Logintest extends Baseclass{

	@Test(priority = 1)
	public void saulog() throws Exception
	{
		test=extent.createTest("saulogtest");//need to enter in every testmethod to be displayed in report
		ob.login("standard_user", "secret_sauce");
		ob.loginclick();
		Thread.sleep(2000);
	}
	
	@Test(priority = 2)
	public void logverification()
	{
		test=extent.createTest("logverificationtest");
		String expurl="https://www.saucedemo.com/inventory.html";
		String acturl=driver.getCurrentUrl();
		Assert.assertEquals(acturl, expurl,"invalid login");
	}
}
