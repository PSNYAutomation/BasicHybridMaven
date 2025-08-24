package com.automation.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
	
	WebDriver driver; 
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		
	//Objects 
	@FindBy (name = "firstname")
	WebElement firstName;
	
	@FindBy (name = "lastname")
	WebElement lastName;
	
	@FindBy (id = "AccountFrm_email")
	WebElement eMail;
	
	@FindBy (id = "AccountFrm_address_1")
	WebElement address_1;
	
	@FindBy (id = "AccountFrm_city")
	WebElement cityField;
	
	
	//Country 
	@FindBy (name = "country_id")
	WebElement countryId;
	
	@FindBy (xpath = "//select[@name='country_id']")
	WebElement countryDropdown;		
	
	//Region/state 
		@FindBy (name = "zone_id")
		WebElement stateId;
		
		@FindBy (xpath = "//select[@name='zone_id']")
		WebElement stateDropdown;	
		
		@FindBy (name = "postcode")
		WebElement zipCode;	
		
		@FindBy (name = "loginname")
		WebElement loginName;	
		
		@FindBy (name = "password")
		WebElement passWord;	
			
		@FindBy (name = "confirm")
		WebElement confirmPassWord;	
		
		@FindBy (name = "agree")
		WebElement privacyPolicy;	
		
		@FindBy (xpath = "//button[@title='Continue']")
		WebElement continueButton;
		

	//Action Method 
				
		public void clickOnContinueButton() {
			continueButton.click();
		}
		
		public void clickOnPrivacyPolicy() {
			privacyPolicy.click();
		}
		
		public void insertConfirmPassWord(String password) {
			confirmPassWord.sendKeys(password);
		}
		public void insertPassWord(String password) {
			passWord.sendKeys(password);
		}
		
		public void insertLoginName(String loginname) {
			loginName.sendKeys(loginname);
		}
		
		public void insertPonstCode(String zipcode) {
			zipCode.sendKeys(zipcode);
		}
		
		
	public void selectState(String value) {
		stateId.click();
		Select stateSelect = new Select(stateDropdown);
		stateSelect.selectByValue(value);
	}
	
	
	public void selectCountry(String value) {
		countryId.click();
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue(value);
	}
	
	public void insertFirstName(String firstname) {
		firstName.sendKeys(firstname);
	}
	
	public void insertLastName(String lastname) {
		lastName.sendKeys(lastname);
	}
	
	public void insertEmail(String mail) {
		eMail.sendKeys(mail);
	}
	
	public void insertAddress1(String address1) {
		address_1.sendKeys(address1);
	}
	
	public void insertCity(String city) {
		cityField.sendKeys(city);
	}
	
	
	
	
	
	
	

}
