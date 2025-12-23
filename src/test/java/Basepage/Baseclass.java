package Basepage;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Loginpage.Checkoutpage;
import Loginpage.Saucecart;
import Loginpage.Saucehome;
import Loginpage.Saucelogin;

public class Baseclass {

	public static WebDriver driver;
	
	public static Saucelogin ob;
	public static Saucehome ob1;
	public static Saucecart ob2;
	public static Checkoutpage ob3;
	
	public static ExtentSparkReporter reporter;//to create report
	public static ExtentTest test;//for updations
	public static ExtentReports extent;//for adding new entries or details
	
	@BeforeTest
	public void open()
	{
		reporter=new ExtentSparkReporter("./Reports/saucereport.html");//to set path and name of report
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional test");
		reporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Windows 10");
		extent.setSystemInfo("Testname", "Saucetest");
		extent.setSystemInfo("Browsername", "Google Chrome");
		
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void object()
	{
		ob=new Saucelogin(driver);
		ob1=new Saucehome(driver);
		ob2=new Saucecart(driver);
		ob3=new Checkoutpage(driver);
	}
	
	//@BeforeMethod
	//public void bfrmethod(Method meth)
	//{
		//lo=new Saucelogin(driver);
		//ho=new Saucehome(driver);
		
	//}
	
	@AfterMethod
	public void browserclose(ITestResult result)throws IOException //itestresult to get the previous test details
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "Test case failed is"+result.getName());
			test.log(Status.FAIL, "Test case failed is"+result.getThrowable());//to know what the error is
			String screenshotpath=screenshotmethod(driver, result.getName());
			test.addScreenCaptureFromBase64String(screenshotpath);
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "Test case skipped is"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "Test case passed is"+result.getName());
			String screenshotpath=screenshotmethod(driver, result.getName());
			test.addScreenCaptureFromBase64String(screenshotpath);
		}
	}
	 public static String screenshotmethod(WebDriver driver,String screenshotname) throws IOException
	 {
		 File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 String destination="./Screenshot/"+screenshotname+".jpeg";
		 FileHandler.copy(src, new File(destination));//use selenium filehandler
		 return destination;
	 }
	
	@AfterTest
	public void close()
	{
		extent.flush();//need to use for the after method to work or display in report
		driver.close();
	}
}
