package com.qa.demoshop.basetest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.qa.demoshop.driverfactory.BrowserManager;
import com.qa.demoshop.pageobjects.Computer;
import com.qa.demoshop.pageobjects.Electronics;
import com.qa.demoshop.pageobjects.RegisterPage;
import com.qa.demoshop.pageobjects.WelcomePage;

public class BaseTest {
protected Properties prop;
protected WebDriver driver;
protected WelcomePage wp;
protected RegisterPage rp;
protected Computer c;
protected Electronics e;
@BeforeClass
public void browserSetUp() throws Exception{
	BrowserManager bm=new BrowserManager();
	readProperty();
	driver=bm.launchBrowser("chrome");
	driver.get("https://demowebshop.tricentis.com/");//open the websites
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	//Initialization the welcomepage object after setting up webdriver
	wp=new WelcomePage(driver);
}
@AfterClass
public void teardownBrowser() {
	//screenshot
	driver.quit();
	
}
public void readProperty()throws Exception{
	prop = new Properties();
	FileInputStream fis=new FileInputStream("./testdata/Config.properties");
	prop.load(fis);
	
}
}
