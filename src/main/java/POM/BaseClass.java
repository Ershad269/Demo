package POM;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.ninzacrm.genericutility.ExcelUtility;
import com.ninzacrm.genericutility.FileUtility;

public class BaseClass {

protected WebDriver driver = null;
	
	@BeforeSuite
	public void beforesuite() {
	Reporter.log("conneting to Db", true);	
} 

@BeforeClass
public void beforeclass(){
	 driver = new ChromeDriver();
	 driver.manage().window().maximize();     
	 
	 
}

@BeforeMethod
public void beforemethod() throws InterruptedException, IOException {
	
    FileUtility fUtil = new FileUtility();
     String URL = fUtil.toGetDataFromPropertiesfile("url");
     String USERNAME = fUtil.toGetDataFromPropertiesfile("username");
     String PASSWORD = fUtil.toGetDataFromPropertiesfile("password");
     driver.get(URL);
	 POM.CreateCampaign cp = new CreateCampaign(driver) ;
	 cp.getLoginid().sendKeys(USERNAME);
	 cp.getPassword().sendKeys(PASSWORD);
	 cp.getSignbtn().click();
	 Thread.sleep(3000);
	
	
	
    
	
}
@AfterMethod
public void aftermehtod() {
	Reporter.log("logout", true);
}


@AfterClass
public void afterclass() {
	//driver.quit();
		
}

@AfterSuite
public void aftersuite() {
	Reporter.log("closing DB", true);
	Reporter.log("===================", true);
}
}
