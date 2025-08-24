package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//Objects 
	@FindBy(xpath="(//a[contains(text(),'Books')])[2]")
	WebElement bookTab;	
	
	//Action Methods
	 public void clickOnBookTab() {
		 bookTab.click();
	 }
	
	

}
