package harcoding;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithStatusAndDesc {

	public static void main(String[] args) {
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
		driver.findElement(By.name("campaignName")).sendKeys("NinzaProjecttmk");
		
		driver.findElement(By.name("campaignStatus")).sendKeys("Active");
		
		WebElement targetsize = driver.findElement(By.name("targetSize"));
	
		targetsize.clear();
		targetsize.sendKeys("6");
		
		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("NinzrCRM");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		//to inspect the toast message
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		//for verification
		if(msg.contains("NinzaProjecttmk"))
		{
			System.out.println("campaign is created");
		}else {
			System.out.println("campaign is not created");
		}
		WebElement profile = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(profile).click().perform();//to over on profile icon
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		
	}

}
