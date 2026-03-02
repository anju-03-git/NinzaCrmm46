package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;


import genericUtility.ExcellUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {

	public static WebDriver sdriver=null;//only for listners
	public PropertyUtility plib=new PropertyUtility();
	public ExcellUtility elib=new ExcellUtility();
	public SeleniumUtility slib=new SeleniumUtility();
	public JavaUtility jlib=new JavaUtility();
	public WebDriver driver=null;// declare it globally so that other annotaion method can use that like closing the browser
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforesuite()
	{
		Reporter.log("establish db connection===before suite",true);
	}
	
	@AfterSuite(groups = {"smoke","regression"})
	public void aftersuite()
	{
		Reporter.log("closing db connection--after suite",true);
	
	}
	
	@BeforeTest(groups = {"smoke","regression"})
	public void beforetest()
	{
		Reporter.log("used for parallel testing--before test",true);
	}
	
	@AfterTest(groups = {"smoke","regression"})
	public void aftertest()
	{
		Reporter.log("used for parallel testing--aftertest",true);
	}

	//@Parameters("BROWSER") //used for parrale testing
	@BeforeClass(groups = {"smoke","regression"})
	public void beforeclass() throws IOException
	{
		//read data from command line
		//String BROWSER = System.getProperty("browser");
		//comment this line to read the browser from command line
		String BROWSER 	=plib.toReadDataFromPropertyFile("browser");//browser we will read from properties file and plib from
		//String BROWSER=browser;
		if(BROWSER.equals("chrome"))
		{
			ChromeOptions settings=new ChromeOptions();
			Map<String, Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(settings);
		}else if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		sdriver=driver;
		slib.toMaximizeWe(driver);
		slib.toGiveImplictWaitTime(driver);
	}
	
	@AfterClass(groups = {"smoke","regression"})
	public void afterclass() 
	{
		driver.quit();
	}
	
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforemethod() throws IOException
	{
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME =plib.toReadDataFromPropertyFile("username");
		String PASSWORD	=plib.toReadDataFromPropertyFile("password");
		driver.get(URL);
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
	}
	
	@AfterMethod(groups = {"smoke","regression"})
	public void aftermethod() throws IOException
	{
		HomePage hp=new HomePage(driver);
		WebElement profile = hp.getUsericon();
		slib.toClickOnElement(driver, profile);
		hp.getLogoutbutton().click();
	}
}
