package TakeScreenshots;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import genericUtility.SeleniumUtility;


public class NinzaCrm {

	public static void main(String[] args) throws IOException {
	
		SeleniumUtility slib=new SeleniumUtility();
		Date d=new Date();
		//to remove the extra space and make date as string we used to string() and replace method
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		WebDriver driver=new ChromeDriver();
		slib.toMaximizeWe(driver);
		slib.toGiveImplictWaitTime(driver);
	
		
		driver.get("http://49.249.28.218:8098/");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		//concatenate the file name so that different screenshots file has created
		File perm= new File("./ScreenShots/ninzacrm_"+newdate+".png"); 
		FileHandler.copy(temp, perm);
	}
}
