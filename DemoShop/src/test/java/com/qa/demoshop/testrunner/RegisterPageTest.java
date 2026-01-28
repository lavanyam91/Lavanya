package com.qa.demoshop.testrunner;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.demoshop.basetest.BaseTest;

public class RegisterPageTest extends BaseTest
{
	@BeforeMethod
	public void testSetUp()
	{
		rp=wp.clickRegister();
	}
	@Test(priority = 0)
	public void registerVerifyTest() 
	{
		String actualHeading=rp.verifypageHeading();
		Assert.assertEquals(actualHeading, "Register");
		Reporter.log("The Actual heading is:"+actualHeading+"The expected heading is:"+"Register"+true);
	}
	@Test(priority = 1)
	public void enterPersonalDetails() 
	{
		rp.selectGenderFemale();
		rp.enterPersonalDetails("lava", "anya", "hdj.com");
		rp.createPassword("lavzzz");
		Reporter.log("Successfully executed test of creating user",true);
	}
}
