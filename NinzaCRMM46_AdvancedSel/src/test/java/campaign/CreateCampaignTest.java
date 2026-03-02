package campaign;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import genericUtility.ExcellUtility;

import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listener.ListenerImplementaion.class)
public class CreateCampaignTest extends BaseClass {

	@Test(groups = "smoke")
	public void CreateCampaignWithMandatoryFieldTest() throws IOException	
		{
		
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignbutton().click();
		
		//createcampaignpage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		String cn = CAMPAIGNNAME+ jlib.randomAlphabet();
		ccp.getCampaignnname().sendKeys(cn);
		//driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME+ Upper);// both will do the same 
		WebElement targetsize = ccp.getTargetsize();
		targetsize.clear();
		targetsize.sendKeys(TARGETSIZE);
		ccp.getCreatecampaignbutton().click();
		//to inspect the toast message
		WebElement toastmsg = hp.getTostmsg();
		slib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		//for verification
		Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
	
	}
	@Test(groups = "smoke")
	public void CreateCampaignWithExpectedDateTest() throws IOException	
		{
				String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
				String TARGETSIZE = elib.toReadDataFromExcelFile("sheet2", 1, 1);
	
				//Homepage
				HomePage hp=new HomePage(driver);
				hp.getCreatecampaignbutton().click();
				
				//createCAmpaign page
				CreateCampaignPage ccp=new CreateCampaignPage(driver);
				String cn = CAMPAIGNNAME+jlib.randomAlphabet();
				ccp.getCampaignnname().sendKeys(cn);
				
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
				/*if(msg.contains(CAMPAIGNNAME))
				{
					System.out.println("campaign is created");
				}else {
					System.out.println("campaign is not created");
				}
				*/
				//for vertifiaction in testng use assesrtion
				Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
		}
	
	@Test(groups = "regression")
	public void CreateCampaignWithStatusAndDescTest() throws IOException	
		{
		ExcellUtility elib=new ExcellUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		String STATUS = elib.toReadDataFromExcelFile("Sheet2", 1, 2);
		String DESCRIPTION = elib.toReadDataFromExcelFile("Sheet2", 1, 3);
		
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaignbutton().click();
	
		//createcampaginpage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		String cn = CAMPAIGNNAME+jlib.randomAlphabet();
		ccp.getCampaignnname().sendKeys(cn);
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
		Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
		}
}
