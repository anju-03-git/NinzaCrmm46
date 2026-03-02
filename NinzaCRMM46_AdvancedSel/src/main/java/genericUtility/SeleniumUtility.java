package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v140.page.model.FileHandler;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtility {

	
	public void toMaximizeWe(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public void toGiveImplictWaitTime(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	public void explicitWait(WebDriver driver, WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	public void selectByIndex(WebElement ele,int index)
	{
		Select sel=new Select(ele);
		sel.selectByIndex(index);
	}
	public void selectByValue(WebElement ele,String value)
	{
		Select sel=new Select(ele);
		sel.selectByValue(value);
	}
	public void selectByVisibleText(WebElement ele,String text) {
		Select sel=new Select(ele);
		sel.selectByVisibleText(text);
		
	}
	
	public void selectByContainsVisibleText(WebElement ele,String text) {
		Select sel=new Select(ele);
		sel.selectByContainsVisibleText(text);
		
	}
	public void toQuit(WebDriver driver)
	{
		driver.quit();
	}
	
	public void toMouseHover(WebDriver driver, WebElement ele)
	{
        Actions act = new Actions(driver);
       act.moveToElement(ele).perform();
	}
	
	public void toClickOnElement(WebDriver driver, WebElement ele)
	{
        Actions act = new Actions(driver);
       act.moveToElement(ele).click().perform();
	}
	
	public void todoubleClickOnElement(WebDriver driver, WebElement ele)
	{
        Actions act = new Actions(driver);
       act.doubleClick(ele).perform();
	}
	
	public static void torightClickOnElement(WebDriver driver, WebElement ele)
	{
        Actions act = new Actions(driver);
       act.contextClick(ele).perform();
	}
	
	public void passInput(WebDriver diver,WebElement ele,String text)
	{
		Actions act=new Actions(diver);
		act.click(ele).sendKeys(text).perform();
	}
	
	public void takesScreenshot(WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./errorshot/\"+filename+\".png");
		org.openqa.selenium.io.FileHandler.copy(temp, perm);
	}
	
	public void toScrollby(WebDriver driver,int x,int y)
	{
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("window.scrolly("+x+","+y+")");
	}
}
