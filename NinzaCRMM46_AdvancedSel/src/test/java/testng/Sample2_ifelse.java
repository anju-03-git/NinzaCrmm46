package testng;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Sample2_ifelse {

	@Test
	public void demo()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/ ");
		@Nullable
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		String expectedTitle="Ninza";
		if(actualTitle.equals(expectedTitle))
		{
			System.out.println("pass");
		}else
		{
			System.out.println("fail");
		}
	}
}
