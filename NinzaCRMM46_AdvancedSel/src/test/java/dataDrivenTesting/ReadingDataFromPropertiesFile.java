package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		//1.create object of FileInputStram
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\commondata.properties");
		
		//2.create object of Properties
		Properties prop= new Properties();
		
		//3.load all the keys
		prop.load(fis);
		
		//4.read the data
		String BROWSER = prop.getProperty("browser");
		String URL =prop.getProperty("url");
		String USERNAME =prop.getProperty("username");
		String PASSWORD =prop.getProperty("password");
		
		/*System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
	 	*/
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
			
		}driver=new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.cssSelector("[type='submit']")).click();
	}

}
