package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	
	public CreateCampaignPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="campaignName")
	private WebElement campaignnname;
	
	@FindBy(name="campaignStatus")
	private WebElement campaignstatus;
	
	@FindBy(name="targetSize")
	private WebElement targetsize;
	
	@FindBy(name="expectedCloseDate")
	private WebElement expectedclosedate;
	
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement description;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createcampaignbutton;

	public WebElement getCampaignnname() {
		return campaignnname;
	}

	public WebElement getCampaignstatus() {
		return campaignstatus;
	}

	public WebElement getTargetsize() {
		return targetsize;
	}

	public WebElement getExpectedclosedate() {
		return expectedclosedate;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getCreatecampaignbutton() {
		return createcampaignbutton;
	}
	
	
}
