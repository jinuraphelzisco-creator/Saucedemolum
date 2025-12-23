package Testpage;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepage.Baseclass;
import Loginpage.Saucecart;

public class Checkouttest extends Baseclass{

	@Test(priority = 10)
	public void chkouttextver()
	{
		test=extent.createTest("chkouttextvertest");
		boolean chkout=ob3.chkouttextdisplayed();
		Assert.assertTrue(chkout, "Text not avail");
	}
	
	@Test(priority = 11)
	public void chkoutform()
	{
		test=extent.createTest("chkoutformtest");
		ob3.checkoutvalue("jinu", "raphel", "680722");
	}
	
	@Test(priority = 12)
	public void checkoutclk()
	{
		test=extent.createTest("checkoutclktest");
		ob3.checkoutcontinueclick();
	}
	
	@Test(priority = 13)
	public void cartfinishclick()
	{
		test=extent.createTest("cartfinishclicktest");
		ob3.cartfinish();
	}
	
	@Test(priority = 14)
	public void backhomeclick()
	{
		test=extent.createTest("backhomeclicktest");
		ob3.backhome();
	}
}
