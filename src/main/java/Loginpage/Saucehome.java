package Loginpage;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Saucehome {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[1]/div[2]/div")
	WebElement swagtext;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement swagdrop;
	
	
	
	public Saucehome(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void dropdown(String drp)
	{
		Select sel=new Select(swagdrop);
		sel.selectByIndex(2);
	}
	public boolean verifyswagtext()
	{
		return swagtext.isDisplayed();
	}
	public void swagcartclick() throws Exception
	{
		
		List<WebElement> swagcart=driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
		for(WebElement btn:swagcart)
		{
			btn.click();
			Thread.sleep(1000);
		}
	}
}
