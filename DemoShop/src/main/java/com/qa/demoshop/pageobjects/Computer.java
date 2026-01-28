package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Computer extends BasePage {
	private By comp=By.xpath("(//a)[32]");
	private By img=By.xpath("//img[@title='Show products in category Desktops']");
	private By cart=By.xpath("//input[@value='Add to cart']");
	
	public Computer(WebDriver driver) {
		super(driver);
	}
	public String VerifyTitle(){
		WebElement verifyingtitle = driver.findElement(comp);
		String text = verifyingtitle.getText();
		return text;
	}
	public void clickAction() {
		driver.findElement(comp).click();
		driver.findElement(img).click();
		driver.findElement(cart).click();
		
	}

}
