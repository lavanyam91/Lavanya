package com.qa.demoshop.driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserManager {
	private WebDriver driver;
	
	public WebDriver launchBrowser(String browserName) {
		System.out.println("Browser name is:"+browserName);
		switch(browserName.trim().toLowerCase()) {
		case "chrome":driver=new ChromeDriver();
		break;
		case "firefox":driver=new FirefoxDriver();
		break;
		case "edge":driver=new EdgeDriver();
		break;
		default:System.out.println("Invalid");
		}
		return driver;
	}

}
