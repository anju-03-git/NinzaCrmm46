package harcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IntegrationProgram {

	public static void main(String[] args) throws InterruptedException {
		//to avoid the pop up after login
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);

		WebDriver driver=new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
		driver.get("http://49.249.28.218:8098/ ");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("SamsungSa");
		WebElement targetsize = driver.findElement(By.name("targetSize"));
		targetsize.clear();
		targetsize.sendKeys("6");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//click on contacts
		driver.findElement(By.linkText("Contacts")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[.='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("NinzaaFramework");
		driver.findElement(By.name("title")).sendKeys("projectNm");
		driver.findElement(By.name("contactName")).sendKeys("anjumk");
		driver.findElement(By.name("mobile")).sendKeys("9696543210");
		
		//capture the parent id
		String parentid = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//*[local-name()='svg' and @class='svg-inline--fa fa-plus ']")).click();
		//capture  all the window session id
		Set<String> allid = driver.getWindowHandles();
		
		//switch the driver control to specfic page
		allid.remove(parentid);
		for (String childid : allid) //as get.windowhandles() return set of ids so to iterate over multiple ids and focus to a specific window
			{
			driver.switchTo().window(childid);// focusto a specific window
			WebElement searchcriteria = driver.findElement(By.id("search-criteria"));
			searchcriteria.click();
			
			Select obj1=new Select(searchcriteria);
			obj1.selectByContainsVisibleText("Campaign Name");
			
			driver.findElement(By.id("search-input")).sendKeys("SamsungSa");
			driver.findElement(By.xpath("//button[text()='Select']")).click();
			driver.switchTo().window(parentid);	
			}
			driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
			WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(toastmsg));
			String msg = toastmsg.getText();
			//for verification
			if(msg.contains("anjumk"))
			{
				System.out.println("contact is created");
			}else {
				System.out.println("contact is not created");
			}
		
		WebElement profile = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(profile).click().perform();//to over on profile icon
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		
	}

}
