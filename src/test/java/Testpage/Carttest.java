package Testpage;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepage.Baseclass;

public class Carttest extends Baseclass{

	@Test(priority = 7)
	public void Saucecartclick()
	{
		test=extent.createTest("Saucecartclicktest");
		ob2.cartclick();
	}
	
	@Test(priority = 8)
	public void carttextverification()
	{
		test=extent.createTest("carttextverificationtest");
		boolean crttxt=ob2.carttextver();
		Assert.assertTrue(crttxt, "not available");
	}
	
	@Test(priority = 9)
	public void cartcheckoutver() 
	{
		test=extent.createTest("cartcheckoutvertest");
		ob2.cartcheckout();
	}
	
}
