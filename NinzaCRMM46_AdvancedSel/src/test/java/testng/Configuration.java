package testng;

import org.testng.annotations.BeforeClass;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Configuration {

	@Test
	public void testcase1()
	{
		Reporter.log("hello everyone", true);
	}
	
	@Test
	public void testcase2()
	{
		Reporter.log("hello to student",true);
	}
	@BeforeSuite
	public void beforesuite()
	{
		Reporter.log("establish db connection===before suite",true);
	}
	
	@AfterSuite
	public void aftersuite()
	{
		Reporter.log("closing db connection--after suite",true);
	
	}
	
	@BeforeTest
	public void beforetest()
	{
		Reporter.log("used for parallel testing--before test",true);
	}
	
	@AfterTest
	public void aftertest()
	{
		Reporter.log("used for parallel testing--aftertest",true);
	}

	@BeforeClass
	public void beforeclass()
	{
		Reporter.log("launch the browser --before class",true);
	}
	
	@AfterClass
	public void afterclass()
	{
		Reporter.log("close the browser --after class",true);
	}
	
	@BeforeMethod
	public void beforemethod()
	{
		Reporter.log("login to application --before method",true);
	}
	
	@AfterMethod
	public void afetrmethod()
	{
		Reporter.log("logout to application --after method",true);
	}
}
