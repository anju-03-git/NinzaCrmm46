package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductPage {
	
	public CreateProductPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement addproductbutton;
	
	@FindBy(name = "productName")
	private WebElement productname;
	
	@FindBy(name = "productCategory")
	private WebElement productcategory;
	
	@FindBy(name = "quantity")
	private WebElement qty;
	
	@FindBy(name = "price")
	private WebElement price;
	
	@FindBy(name = "vendorId")
	private WebElement vendorid;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addbutton;

	public WebElement getAddproductbutton() {
		return addproductbutton;
	}

	public WebElement getProductname() {
		return productname;
	}

	public WebElement getProductcategory() {
		return productcategory;
	}

	public WebElement getQty() {
		return qty;
	}

	public WebElement getPrice() {
		return price;
	}

	public WebElement getVendorid() {
		return vendorid;
	}

	public WebElement getAddbutton() {
		return addbutton;
	}
	
	
	
}
