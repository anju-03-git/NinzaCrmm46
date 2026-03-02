package implementation;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcellUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithStatusAndDesc {

	public static void main(String[] args) throws IOException {
		
		// call the method from prpertyutility class to read the data from properties file
		PropertyUtility plib=new PropertyUtility();
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME =plib.toReadDataFromPropertyFile("username");
		String PASSWORD	=plib.toReadDataFromPropertyFile("password");
		String BROWSER 	=plib.toReadDataFromPropertyFile("browser");
		
		//call the method to readdatafromexcel() from excelUtility class to read the data from excel file
		ExcellUtility elib=new ExcellUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		String STATUS = elib.toReadDataFromExcelFile("Sheet2", 1, 2);
		String DESCRIPTION = elib.toReadDataFromExcelFile("Sheet2", 1, 3);
		
		// to call the method from javautility class
		JavaUtility jlib=new JavaUtility();
		//to call the method from Selenium utility class
		SeleniumUtility slib=new SeleniumUtility();
		
		//to avoid the pop up after login
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver(settings);
		}else if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		
		slib.toMaximizeWe(driver);
		slib.toGiveImplictWaitTime(driver);
		driver.get(URL);
		
		//login page
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
	
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignbutton().click();
	
		//createcampaginpage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignnname().sendKeys(CAMPAIGNNAME+jlib.randomAlphabet());
		ccp.getCampaignstatus().sendKeys(STATUS);
		WebElement targetsize = ccp.getTargetsize();
		targetsize.clear();
		targetsize.sendKeys(TARGETSIZE);
		ccp.getDescription().sendKeys(DESCRIPTION);
		ccp.getCreatecampaignbutton().click();
		
		//to inspect the toast message
		WebElement toastmsg = hp.getTostmsg();
		slib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		//for verification
		if(msg.contains(CAMPAIGNNAME))
		{
			System.out.println("campaign is created");
		}else {
			System.out.println("campaign is not created");
		}
		WebElement profile = hp.getUsericon();
		slib.toClickOnElement(driver, profile);
		hp.getLogoutbutton().click();
		driver.quit();
	}

}
