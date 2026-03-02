package testng;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAsserstion {

	@Test
	public void demo()
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://49.249.28.218:8098/ ");
	@Nullable
	String actualTitle = driver.getTitle();
	//System.out.println(actualTitle);
	String expectedTitle="Ninza";
	
	Assert.assertEquals(actualTitle, expectedTitle);
	System.out.println("successfull");
	}
}
