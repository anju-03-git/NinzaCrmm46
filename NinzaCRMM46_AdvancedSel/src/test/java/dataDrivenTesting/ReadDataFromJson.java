package dataDrivenTesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadDataFromJson {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub

		FileReader reader=new FileReader("./src\\test\\resources\\Commondata.json");
		JSONParser jsonparser=new JSONParser();
		Object javaobject = jsonparser.parse(reader);//read teh data from jason file
		JSONObject obj = (JSONObject)javaobject;//downcast to JSONObject from javaobect as reading data from object class is  difficult
		String BROWSER = obj.get("browser").toString();// ovridde tostring() to get string value as its returntype is object
		String URL = obj.get("url").toString();
		String USERNAME = obj.get("username").toString();
		String PASSWORD = obj.get("password").toString();
		
		// to handle the popup
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver(settings);
			
		}else if(BROWSER.equals("edge"))
		{
			driver=new EdgeDriver();
			
		}else if(BROWSER.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
	}

}
