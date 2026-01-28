package com.qa.demoshop.testrunner;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.demoshop.basetest.BaseTest;
import com.qa.demoshop.pageobjects.Computer;
import com.qa.demoshop.pageobjects.Electronics;

public class ElectronicsTestCase extends BaseTest {
	@BeforeMethod
	public void setup()
	{
		e=wp.clickElec();
	}
	@Test(priority = 0)
		public void VerifyTitle() 
		{
			String actualHeading = e.verifyHeading();
			Assert.assertEquals(actualHeading,"Electronics");
			Reporter.log("The actual heading is"+actualHeading+"the expected heading is"+"Electronics",true);
		}
	@Test(priority=1)
	public void clickElectronics() {
		Electronics e=new Electronics(driver);
		e.clickElectronics();
		
	}
}
