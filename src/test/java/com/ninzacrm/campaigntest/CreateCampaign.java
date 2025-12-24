package com.ninzacrm.campaigntest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.ninzacrm.genericutility.ExcelUtility;

import POM.BaseClass;
import POM.HomePage;

public class CreateCampaign extends BaseClass {
	
	/**
	 * launch the browser and enter username and password and check whether able to login or not
	 */
	
	
	@Test
	public void toCreateCampaign() throws EncryptedDocumentException, IOException, InterruptedException {

		HomePage hp = new HomePage(driver);
		hp.getCampaigns().click();
		Thread.sleep(3000);
		
		hp.getCreateCampaignBtn().click();
		
		ExcelUtility Eutil= new ExcelUtility();
		String CNAME = Eutil.oGetDataFromExcel("CAMPAIGN", 0, 1);
		String TSIZE = Eutil.oGetDataFromExcel("CAMPAIGN", 0, 3);
		String TAUDI = Eutil.oGetDataFromExcel("CAMPAIGN", 0, 5);
		
		
		POM.CreateCampaign c1 = new POM.CreateCampaign(driver);
		c1.getCname().sendKeys(CNAME);
		c1.getTsize().sendKeys(TSIZE);
		c1.getTaudiance().sendKeys(TAUDI);
		c1.getDescription().sendKeys("abcd");
		c1.getSubmit().click();
		
	}

}
