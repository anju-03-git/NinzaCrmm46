package implementation;


import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcellUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.CreateProductPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateProductWithMandatoryField {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		// call the method from prpertyutility class to read the data from properties file
		PropertyUtility plib=new PropertyUtility();
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME =plib.toReadDataFromPropertyFile("username");
		String PASSWORD	=plib.toReadDataFromPropertyFile("password");
		String BROWSER 	=plib.toReadDataFromPropertyFile("browser");
		
		//call the method toreaddatafromexcel  fromExcelUtilityclass
		ExcellUtility elib=new ExcellUtility();
		String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet3", 1, 0);
		String PRODUCTCATEGORY = elib.toReadDataFromExcelFile("Sheet3", 1, 1);
		String QUANTITY = elib.toReadDataFromExcelFile("Sheet3", 1, 2);
		String PRICE = elib.toReadDataFromExcelFile("Sheet3", 1, 3);
		String VENDOR = elib.toReadDataFromExcelFile("Sheet3", 1, 4);
		
		//call the method from java utlity class
		JavaUtility jlib=new JavaUtility();
		//call the method from selenium utility class
		SeleniumUtility slib=new SeleniumUtility();
		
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
			driver=new EdgeDriver();
		}
		
		slib.toMaximizeWe(driver);
		slib.toGiveImplictWaitTime(driver);
		driver.get(URL);
		
		//login page//to avoid hardcoding of locators for login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
		
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.getProductslink().click();
		
		//createPrdouctpage
		CreateProductPage cpp=new CreateProductPage(driver);
		cpp.getAddproductbutton().click();
		cpp.getProductname().sendKeys(PRODUCTNAME+jlib.randomNumber());//call tyhe method from generic java utility class to give random numbers
		WebElement category = cpp.getProductcategory();
		slib.selectByContainsVisibleText(category, PRODUCTCATEGORY);
		WebElement qty = cpp.getQty();
		qty.clear();
		qty.sendKeys(QUANTITY);
		WebElement price = cpp.getPrice();
		price.clear();
		price.sendKeys(PRICE);
		WebElement vendor = cpp.getVendorid();
		vendor.click();
		slib.selectByContainsVisibleText(vendor, VENDOR);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement toastmsg = hp.getTostmsg();
		slib.explicitWait(driver, toastmsg);
		String msg = toastmsg.getText();
		
		if (msg.contains(PRODUCTNAME)) {
			System.out.println("product is added");
			
		}else {
			System.out.println("product is not added");
		}
		
		WebElement profile = hp.getUsericon();
		slib.toClickOnElement(driver, profile);
		hp.getLogoutbutton().click();
		driver.quit();
		
	}

}
