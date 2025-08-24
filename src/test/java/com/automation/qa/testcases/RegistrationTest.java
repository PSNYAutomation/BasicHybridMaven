package com.automation.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.pages.MyAccountPage;
import com.automation.qa.pages.RegistrationPage;
import com.automation.qa.utils.Utilities;

public class RegistrationTest extends Base {

	public WebDriver driver;
	LoginPage loginPage;
	RegistrationPage registrationPage;
	
	public RegistrationTest() {
		super();
	}
	

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void setUp() {
		driver = openBrowserLaunchApp(prop.getProperty("browserName"));
	}

	// This test is failing most of the time. I need to find out the cause 
	
	@Test(priority = 1)
	public void registerWithMandatoryFields() {
		loginPage = new LoginPage(driver);
		loginPage.clickOnContinueBtn();
		
		registrationPage = new RegistrationPage(driver);	
		// first name
		registrationPage.insertFirstName(dataProp.getProperty("firstName"));
		// Last name
		registrationPage.insertLastName(dataProp.getProperty("lastName"));
		// email
		registrationPage.insertEmail(Utilities.randomString() + "@gmail.com");// dynamic
		// address_1
		registrationPage.insertAddress1(dataProp.getProperty("address1"));
		// city
		registrationPage.insertCity(dataProp.getProperty("city"));
		// Country
		registrationPage.selectCountry("223");
		// Region/state
		registrationPage.selectState("3655");
		// Zip code		
		registrationPage.insertPonstCode(dataProp.getProperty("zipCode"));
		// login name
		registrationPage.insertLoginName(Utilities.randomString()); //dynamic 
		// password
		registrationPage.insertPassWord(dataProp.getProperty("password"));
		// password Confirm
		registrationPage.insertConfirmPassWord(dataProp.getProperty("password"));
		// agree
		registrationPage.clickOnPrivacyPolicy();
		// continue
		registrationPage.clickOnContinueButton();
		
		//Success from MyAccountPage
		MyAccountPage myAccountPage = new MyAccountPage(driver);
		Assert.assertTrue(myAccountPage.successDisplayStatus());
	}

	@Test(priority = 2)
	public void registerWithAllFields() {
		// continue
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		// first name
		driver.findElement(By.name("firstname")).sendKeys(dataProp.getProperty("firstName"));
		// Last name
		driver.findElement(By.name("lastname")).sendKeys(dataProp.getProperty("lastName"));
		// email
		driver.findElement(By.id("AccountFrm_email")).sendKeys(Utilities.randomString() + dataProp.getProperty("mailDomain")); // dynamic
		// telephone
		driver.findElement(By.name("telephone")).sendKeys(dataProp.getProperty("telephone"));
		// Fax
		driver.findElement(By.name("fax")).sendKeys(dataProp.getProperty("fax"));

		// Company
		driver.findElement(By.name("company")).sendKeys(dataProp.getProperty("company"));

		// address_1
		driver.findElement(By.id("AccountFrm_address_1")).sendKeys(dataProp.getProperty("address1"));

		// address_2
		driver.findElement(By.name("address_2")).sendKeys(dataProp.getProperty("address2"));

		// city
		driver.findElement(By.id("AccountFrm_city")).sendKeys(dataProp.getProperty("city"));

		// Country
		driver.findElement(By.name("country_id")).click();
		WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='country_id']"));
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue("223");

		// Region/state
		driver.findElement(By.name("zone_id")).click();
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='zone_id']"));
		Select select = new Select(dropdown);
		select.selectByValue("3655");

		// Zip code
		driver.findElement(By.name("postcode")).sendKeys(dataProp.getProperty("zipCode"));

		// login name
		driver.findElement(By.name("loginname")).sendKeys(Utilities.randomString()); // dynamic
		// password
		driver.findElement(By.name("password")).sendKeys(dataProp.getProperty("password"));
		// password Confirm
		driver.findElement(By.name("confirm")).sendKeys(dataProp.getProperty("password"));

		// Newsletter
		driver.findElement(By.id("AccountFrm_newsletter1")).click();

		// agree
		driver.findElement(By.name("agree")).click();
		// continue
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		// adding Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Utilities.EXPLICIT_WAIT_TIME));

		// Success Text
		WebElement successText = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='maintext']")));
//		WebElement successText = driver.findElement(By.xpath("//span[@class='maintext']"));
		Assert.assertTrue(successText.isDisplayed());
	}

	@Test(priority = 3)
	public void registerWithUsedEmail() {
		// continue
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		// first name
		driver.findElement(By.name("firstname")).sendKeys("XYZ34");
		// Last name
		driver.findElement(By.name("lastname")).sendKeys("last25");

		// email *****************************
		driver.findElement(By.id("AccountFrm_email")).sendKeys(prop.getProperty("userEmail")); // static

		// telephone
		driver.findElement(By.name("telephone")).sendKeys("1234567890");
		// Fax
		driver.findElement(By.name("fax")).sendKeys("1234567890");

		// Company
		driver.findElement(By.name("company")).sendKeys("ProSmart");

		// address_1
		driver.findElement(By.id("AccountFrm_address_1")).sendKeys("Louisa 132");

		// address_2
		driver.findElement(By.name("address_2")).sendKeys("Kensington");

		// city
		driver.findElement(By.id("AccountFrm_city")).sendKeys("Brooklyn");

		// Country
		driver.findElement(By.name("country_id")).click();
		WebElement countryDropdown = driver.findElement(By.xpath("//select[@name='country_id']"));
		Select countrySelect = new Select(countryDropdown);
		countrySelect.selectByValue("223");

		// Region/state
		driver.findElement(By.name("zone_id")).click();
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='zone_id']"));
		Select select = new Select(dropdown);
		select.selectByValue("3655");

		// Zip code
		driver.findElement(By.name("postcode")).sendKeys("11218");

		// login name
		driver.findElement(By.name("loginname")).sendKeys(Utilities.randomString()); // dynamic
		// password
		driver.findElement(By.name("password")).sendKeys("testabc123");
		// password Confirm
		driver.findElement(By.name("confirm")).sendKeys("testabc123");

		// Newsletter
		driver.findElement(By.id("AccountFrm_newsletter1")).click();

		// agree
		driver.findElement(By.name("agree")).click();
		// continue
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		// adding Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Error: E-Mail Address is already registered!
		// Error Text
		WebElement warningText = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-error alert-danger']")));

		Assert.assertTrue(warningText.isDisplayed());
	}

	@Test(priority = 4)
	public void registerWithEmptyFields() {

		// clicking on Continue button of Login Page
		driver.findElement(By.xpath("//button[@title='Continue']")).click();
		// continue on Registration page
		driver.findElement(By.xpath("//button[@title='Continue']")).click();

		// Privacy policy error
		String privacyError = driver.findElement(By.xpath("//div[@class='alert alert-error alert-danger']")).getText();
		String expectedPrivacyError = "Error: You must agree to the Privacy Policy!";
		Assert.assertTrue(privacyError.contains(expectedPrivacyError));

		// First Name error message
		String firstNameError = driver.findElement(By.xpath("//span[contains(text(), \"First Name\")]")).getText();
		String expectedFirstnameError = "First Name must be between 1 and 32 characters!";
		Assert.assertEquals(firstNameError, expectedFirstnameError, "Firstname error did not mathch");

		// Last Name error message --
		String lastNameError = driver.findElement(By.xpath("//span[contains(text(), \"Last Name\")]")).getText();
		String expectedLastnameError = "Last Name must be between 1 and 32 characters!";
		Assert.assertEquals(lastNameError, expectedLastnameError, "Lastname error did not mathch");

		// Email Address error message --
		String emailError = driver.findElement(By.xpath("//span[contains(text(), 'Email Address')]")).getText();
		String expectedEmailError = "Email Address does not appear to be valid!";
		Assert.assertEquals(emailError, expectedEmailError, "Email error did not mathch");

		// Address 1 error message --
		String aadress1 = driver.findElement(By.xpath("//span[contains(text(), 'Address 1')]")).getText();
		String expectedAddress1Error = "Address 1 must be between 3 and 128 characters!";
		Assert.assertEquals(aadress1, expectedAddress1Error, "Address 1 error did not mathch");

		// City error message --
		String cityError = driver.findElement(By.xpath("//span[contains(text(), 'City must')]")).getText();
		String expectedCityError = "City must be between 3 and 128 characters!";
		Assert.assertEquals(cityError, expectedCityError, "City error did not mathch");

		// state error message --
		String stateError = driver.findElement(By.xpath("//span[contains(text(), 'Please select')]")).getText();
		String expectedStateError = "Please select a region / state!";
		Assert.assertEquals(stateError, expectedStateError, "State error did not mathch");
		
		// Zip code error message --
		String zipCodeError = driver.findElement(By.xpath("//span[contains(text(), 'Zip')]")).getText();
		String expectedZipCodeError = "Zip/postal code must be between 3 and 10 characters!";
		Assert.assertEquals(zipCodeError, expectedZipCodeError, "Zip code error did not mathch");
		
		// Login Name error message --
		String loginNameError = driver.findElement(By.xpath("//span[contains(text(), 'Login name')]")).getText();
		String expectedLoginNameError = "Login name must be alphanumeric only and between 5 and 64 characters!";
		Assert.assertEquals(loginNameError, expectedLoginNameError, "Login name error did not mathch");
		
		// Password error message
		String passwordError = driver.findElement(By.xpath("//span[contains(text(), 'Password')]")).getText();
		String expectedPasswordError = "Password must be between 4 and 20 characters!";
		Assert.assertEquals(passwordError, expectedPasswordError, "Password error did not mathch");
		

		
		

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
