package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}	
	
	//Objects or WebElements 
	
	@FindBy (name = "loginname")
	WebElement loginName;
	
	@FindBy (name = "password")
	WebElement passWord;
	
	@FindBy (xpath = "//button[@title='Login']")
	WebElement loginButton; 
	
	@FindBy (xpath = "//div[contains(@class, 'alert')]")
	WebElement errorMsg; 
	
	@FindBy (xpath = "//button[@title='Continue']")
	WebElement continueBtn;
	
	//Action Methods 
	public void completeLogin(String name, String pass) {
		loginName.sendKeys(name);
		passWord.sendKeys(pass);
		loginButton.click();		
	}
		
	public void insertLoginName (String name) {
		loginName.sendKeys(name);
	}
	
	public void insertPassword (String pass) {
		passWord.sendKeys(pass);
	}
	
	public void clickLoginBtn () {
		loginButton.click();
	}
	
	
	
	
	public String getErrorMessage() {
	return	errorMsg.getText();
	}
	
	public void clickOnContinueBtn() {
		continueBtn.click();
	}
	
	
	
	
	
	
	
	
	
	

}
