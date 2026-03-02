package harcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryField {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Random rand=new Random();
		int RandomNumber = rand.nextInt(1000);

		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);

		WebDriver driver=new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		driver.get("http://49.249.28.218:8098/ ");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("samsung"+RandomNumber);
		 WebElement category = driver.findElement(By.name("productCategory"));
		 category.click();
		 
		 Select obj1=new Select(category);
		 obj1.selectByVisibleText("Electronics");
		 
		WebElement qty = driver.findElement(By.name("quantity"));
		qty.clear();
		qty.sendKeys("34");
		
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("50000");
		
		WebElement vendor = driver.findElement(By.name("vendorId"));
		vendor.click();
		
		Select obj2=new Select(vendor);
		obj2.selectByContainsVisibleText("Vendor_78713 - (Electronics)");
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		
		String msg = toastmsg.getText();
		
		if (msg.contains("samsung23501")) {
			System.out.println("product is added");
			
		}else {
			System.out.println("product is not added");
		}
		
		WebElement profile = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(profile).click().perform();//to hover on profile icon
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
		
		
		
		
	}

}
