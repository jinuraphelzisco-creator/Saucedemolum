package Loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucecart {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement saucecart;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement saucecarttext;
	@FindBy(name="checkout")
	WebElement saucecheckout;
	
	
	
	public Saucecart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cartclick()
	{
		saucecart.click();
	}
	
	public boolean carttextver()
	{
		return saucecarttext.isDisplayed();
	}
	public void cartcheckout()
	{
		saucecheckout.click();
	}
	
}
