package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage extends BasePage{
	private By pageHeading=By.xpath("//h1[.='Register']");
	private By genderMale=By.id("gender-male");
	private By genderFemale=By.id("gender-female");
	private By firstName=By.id("FirstName");
	private By lastName=By.id("LastName");
	private By email=By.id("Email");
	private By password=By.id("Password");
	private By confirmPassword=By.id("ConfirmPassword");
	private By registerButton=By.id("register-button");
	
	//Initialization
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	public String verifypageHeading()
	{
		WebElement heading=driver.findElement(pageHeading);
		String headingTxt=heading.getText();
		return headingTxt;
	}
	public void enterPersonalDetails(String enterFn,String enterLn,String enterEmail) {
		driver.findElement(firstName).sendKeys(enterFn);
		driver.findElement(lastName).sendKeys(enterLn);
		driver.findElement(email).sendKeys(enterEmail);
	}
	public void selectGenderMale() {
		driver.findElement(genderMale).click();
	}
	public void selectGenderFemale() {
		driver.findElement(genderFemale).click();
	}
	public void createPassword(String enterPsw) {
		driver.findElement(password).sendKeys(enterPsw);
		driver.findElement(confirmPassword).sendKeys(enterPsw);
		driver.findElement(registerButton).click();
	}
}
