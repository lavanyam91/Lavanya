package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WelcomePage extends BasePage {
private By registerlink=By.xpath("//a[.='Register']");
private By computerlink=By.xpath("(//a)[32]");	
private By electronicslink=By.xpath("(//a)[11]");
	public WelcomePage(WebDriver driver)
	{
		super(driver);
	}
	public Computer clickAction()
	{
		driver.findElement(computerlink).click();
		c=new Computer(driver);
		return c;
	}
	public Electronics clickElec() {
		driver.findElement(electronicslink).click();
		e=new Electronics(driver);
		return e;
	}
	public RegisterPage clickRegister() {
		driver.findElement(registerlink).click();//RegisterPage
		rp=new RegisterPage(driver);
		return rp;
	}
}
