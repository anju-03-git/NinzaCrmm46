package testng;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserstion {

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
		
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(actualTitle, expectedTitle, expectedTitle);
		System.out.println("write");
		soft.assertAll();//it should be the last line
		System.out.println("done");// it will not executed or printed
		
	}
}
