package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Electronics extends BasePage {
	private By heading=By.xpath("(//a)[33]");
	private By img=By.xpath("(//img)[2]");
	private By camera=By.xpath("//h2");
	private By compareBtn=By.xpath("(//input[@type='button'])[3]");
	
	public Electronics(WebDriver driver) {
		super(driver);
	}
	public String verifyHeading(){
		WebElement verifyingheading = driver.findElement(heading);
		String text = verifyingheading.getText();
		return text;
	}
	public void clickElectronics() {
		driver.findElement(img).click();
		driver.findElement(camera).click();
		driver.findElement(compareBtn).click();
	}
}
