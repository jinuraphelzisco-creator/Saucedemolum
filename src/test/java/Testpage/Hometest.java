package Testpage;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepage.Baseclass;

public class Hometest extends Baseclass{
	
	@Test(priority = 3)
	public void swagdropdown()
	{
		test=extent.createTest("swagdropdowntest");
		ob1.dropdown(null);
	}
	
	@Test(priority = 4)
	public void swagtextpre()
	{
		test=extent.createTest("swagtextpretest");
		boolean src=ob1.verifyswagtext();
		Assert.assertTrue(src, "not displayed");
	}
	
	@Test(priority = 5)
	public void titleverification()
	{
		test=extent.createTest("titleverificationtest");
		String exptitle="Swag Labs";
		String acttitle=driver.getTitle();
		Assert.assertEquals(acttitle, exptitle,"title error");
	}
	
	@Test(priority = 6)
	public void carttest() throws Exception
	{
		test=extent.createTest("carttesttest");
		ob1.swagcartclick();
	}
}
