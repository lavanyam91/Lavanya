package com.qa.demoshop.testrunner;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.demoshop.basetest.BaseTest;
import com.qa.demoshop.pageobjects.Computer;

public class ComputerTestCases extends BaseTest {
	@BeforeMethod
	public void setup()
	{
		c=wp.clickAction();
	}
	@Test(priority = 0)
		public void VerifyTitle() 
		{
			String actualHeading = c.VerifyTitle();
			Assert.assertEquals(actualHeading,"Computers");
			Reporter.log("The actual heading is"+actualHeading+"the expected heading is"+"Computers",true);
		}
	@Test(priority = 1)
		public void clickActionTest() 
		{
			Computer c=new Computer(driver);
			c.clickAction();
		}
	}
