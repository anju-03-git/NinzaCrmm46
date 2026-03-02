package product;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateProductPage;
import pom.HomePage;

@Listeners(listener.ListenerImplementaion.class)
public class CreateProductTest extends BaseClass{

	@Test(groups = "regression")
	public void CreateProductWithMandatoryFieldTest() throws IOException
	{
			String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet3", 1, 0);
			String PRODUCTCATEGORY = elib.toReadDataFromExcelFile("Sheet3", 1, 1);
			String QUANTITY = elib.toReadDataFromExcelFile("Sheet3", 1, 2);
			String PRICE = elib.toReadDataFromExcelFile("Sheet3", 1, 3);
			String VENDOR = elib.toReadDataFromExcelFile("Sheet3", 1, 4);
		
							
			//Homepage
			HomePage hp=new HomePage(driver);
			hp.getProductslink().click();
				
			//createPrdouctpage
			CreateProductPage cpp=new CreateProductPage(driver);
			cpp.getAddproductbutton().click();
			String pn = PRODUCTNAME+jlib.randomNumber();//call tyhe method from generic java utility class to give random numbers
			cpp.getProductname().sendKeys(pn);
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
			System.out.println(msg);
				
			Assert.assertEquals("Product "+pn+" Successfully Added", msg);	
				
	}
}
