package com.ninzacrm.campaigntest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.CreateCampaign;

public class login {
	
	public static void main(String[] args) throws IOException {
FileInputStream fis = new FileInputStream("./src/test/resources/ninza.properties");
		
		Properties pobj = new Properties();
		
		pobj.load(fis);
		
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		WebDriver driver = new  ChromeDriver();
     	driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get(URL);
		POM.CreateCampaign cc = new CreateCampaign(driver);
		
		
		cc.getLoginid().sendKeys(USERNAME);
		cc.getPassword().sendKeys(PASSWORD);
		cc.getSignbtn().click();
		
	
	}

}
