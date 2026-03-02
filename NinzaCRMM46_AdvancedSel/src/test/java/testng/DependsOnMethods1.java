package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethods1 {

	@Test
	public void sample1()
	{
		Reporter.log("account create",true);
	}
	
	@Test
	public void sample2()
	{
		WebDriver driver=new ChromeDriver(); 
		driver.manage().window().maximize(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-na")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce"); driver.findElement(By.id("login-button")).click();
	}
	
	@Test(dependsOnMethods = {"sample1","sample2"})
	public void sample3()
	{
		Reporter.log("account deleted",true);
	}
}
/* sample 3 skipps as it depends
 * on sample 1 and sample 2 both
 * as sample 2 fails so it skips the 
 * sample3
 */
