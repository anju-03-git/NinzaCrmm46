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

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args) throws IOException {
		
		// call the method from propertyutility class to read the data from properties file
		PropertyUtility plib=new PropertyUtility();
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME 	=plib.toReadDataFromPropertyFile("username");
		String PASSWORD	=plib.toReadDataFromPropertyFile("password");
		String BROWSER 	=plib.toReadDataFromPropertyFile("browser");
	
		//call method from excelUtility class
		ExcellUtility elib=new ExcellUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcelFile("sheet2", 1, 1);
		//call the method from javautility class
		JavaUtility jlib=new JavaUtility();
		//call the method from selenium utility class
		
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
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
		
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignbutton().click();
		
		//createCAmpaign page
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignnname().sendKeys(CAMPAIGNNAME+jlib.randomAlphabet());
		WebElement targetsize = ccp.getTargetsize();
		targetsize.clear();
		targetsize.sendKeys(TARGETSIZE);
		ccp.getExpectedclosedate().sendKeys(jlib.expectedDate());
		ccp.getCreatecampaignbutton().click();
		
		//to inspect the toast message
		WebElement toastmsg = hp.getTostmsg();
		slib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		System.out.println(msg);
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
