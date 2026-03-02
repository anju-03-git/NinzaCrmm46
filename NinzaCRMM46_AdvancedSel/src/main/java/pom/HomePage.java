package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//span[text()='Create Campaign']")
	 private WebElement createcampaignbutton;
	
	@FindBy(linkText = "Products")
	 private WebElement productslink;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement usericon;
	
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement tostmsg;
	
	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement logoutbutton;
	

	public WebElement getLogoutbutton() {
		return logoutbutton;
	}

	public WebElement getCreatecampaignbutton() {
		return createcampaignbutton;
	}

	public WebElement getProductslink() {
		return productslink;
	}

	public WebElement getUsericon() {
		return usericon;
	}

	public WebElement getTostmsg() {
		return tostmsg;
	}
	
	
}
