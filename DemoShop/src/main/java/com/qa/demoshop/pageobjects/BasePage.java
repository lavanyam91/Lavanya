package com.qa.demoshop.pageobjects;

import org.openqa.selenium.WebDriver;

public class BasePage {
		protected WebDriver driver;
		protected RegisterPage rp;
		protected WelcomePage ep;
		protected Computer c;
		protected Electronics e;
		
		public BasePage(WebDriver driver) {
			this.driver=driver;
		}
	}


