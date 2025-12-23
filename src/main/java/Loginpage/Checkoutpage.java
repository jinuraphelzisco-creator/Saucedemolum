package Loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {

	WebDriver driver;
	
	@FindBy(name="firstName")
	WebElement chkoutfirstname;
	@FindBy(name="lastName")
	WebElement chkoutlstname;
	@FindBy(name="postalCode")
	WebElement chkoutpost;
	@FindBy(name="continue")
	WebElement chkoutcontinue;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement chkouttext;
	@FindBy(name="finish")
	WebElement saucecartfinish;
	@FindBy(name="back-to-products")
	WebElement saucebackhome;
	
	
	public Checkoutpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean chkouttextdisplayed()
	{
		return chkouttext.isDisplayed();
	}
	
	public void checkoutvalue(String fn,String ln,String pc)
	{
		chkoutfirstname.sendKeys(fn);
		chkoutlstname.sendKeys(ln);
		chkoutpost.sendKeys(pc);
	}
	public void checkoutcontinueclick()
	{
		chkoutcontinue.click();
	}
	public void cartfinish()
	{
		saucecartfinish.click();
	}
	public void backhome()
	{
		saucebackhome.click();
	}
}
