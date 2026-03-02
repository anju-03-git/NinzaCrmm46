package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver)// have to pass webdriver instance to control  the browser
	{
		PageFactory.initElements(driver, this);// this keyword will have the current page address refernce abd driver will locate the (find by) webelements  in browser 
	}
	@FindBy(id="username")
	private WebElement un;
	
	@FindBy(id="inputPassword")
	private WebElement pwd;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement loginbutton;

	public WebElement getUn() {
		return un;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
	
	
}
