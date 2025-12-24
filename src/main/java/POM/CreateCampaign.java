package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaign {
	
WebDriver driver;
	
	public CreateCampaign(WebDriver driver) {
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(id = "username")
	private WebElement loginid;
	
	@FindBy(id = "inputPassword")
	private WebElement Password;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement signbtn;
	
	@FindBy(name = "campaignName")
	private WebElement Cname;
	
	@FindBy(name = "campaignStatus")
	private WebElement Cstatus;
	
	@FindBy(name = "targetSize")
	private WebElement Tsize;
	
	@FindBy(name = "targetAudience")
	private WebElement Taudiance;
	
	@FindBy(name = "description")
	private WebElement description;
	
	@FindBy(id = "register-button")
	private WebElement regbtn;
	
	@FindBy(xpath  = "//button[@type='submit']")
	private WebElement submit;
	
	
	public WebElement getSubmit() {
		return submit;
	}
	
	public WebElement getRegbtn() {
		return regbtn;

	}
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getLoginid() {
		return loginid;
	}

	public WebElement getPassword() {
		return Password;
	}


	public WebElement getSignbtn() {
		return signbtn;
	}

	

	public WebElement getCname () {
		return Cname;
	}

	public WebElement getCstatus() {
		return Cstatus;
	}


	public WebElement getTsize() {
		return Tsize;
	}


	public WebElement getTaudiance() {
		return Taudiance;
	}

	public WebElement getDescription() {
		return description;
	}
	

	
	

}
