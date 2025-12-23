package Loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Saucelogin {

	WebDriver driver;
	
	@FindBy(name="user-name")
	WebElement sauceun;
	@FindBy(name="password")
	WebElement saucepass;
	@FindBy(name="login-button")
	WebElement saucelogin;
	
	public Saucelogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String un,String pass)
	{
		sauceun.sendKeys(un);
		saucepass.sendKeys(pass);
	}
	public void loginclick() throws Exception
	{
		saucelogin.click();
	}
}
