package com.automation.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.utils.Utilities;

public class LoginTest extends Base{

	public WebDriver driver;
	LoginPage loginPage;
	
	public LoginTest () {
		super();
	}
	
	@Test(priority = 1, dataProvider="LoginData")
	public void validateLoginWithValidCredential(String name, String password) {
		
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(name);
		loginPage.insertPassword(password);
		loginPage.clickLoginBtn();
		String expectedTitle = "My Account";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle, "Login was unsuccessful!");
	}
	
	@DataProvider(name="LoginData")
	public Object[][] supplyTestData() {
		Object[][] data = Utilities.getDataFromExcel("Login");		
		return data;
	}
	

	@Test(priority = 2)
	public void validateLoginWithInvalidCredentials() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(Utilities.randomString());//called the randomString method
		loginPage.insertPassword(dataProp.getProperty("invalidPassword"));
		loginPage.clickLoginBtn();		
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}

	@Test(priority = 3)
	public void validateLoginWithValidNameInvalidPassword() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(prop.getProperty("validName"));
		loginPage.insertPassword(dataProp.getProperty("invalidPassword"));
		loginPage.clickLoginBtn();
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}

	@Test(priority = 4)
	public void validateLoginWithInValidNameValidPassword() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName(dataProp.getProperty("invalidName"));
		loginPage.insertPassword(prop.getProperty("validPassword"));
		loginPage.clickLoginBtn();
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}

	@Test(priority = 5)
	public void validateLoginWithoutCredentials() {
		loginPage = new LoginPage(driver);
		loginPage.insertLoginName("");
		loginPage.insertPassword("");
		loginPage.clickLoginBtn();
		String actualText = loginPage.getErrorMessage();
		Assert.assertTrue(actualText.contains(dataProp.getProperty("errorLoginMessage")));
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@BeforeMethod
	public void setUp() {
		driver = openBrowserLaunchApp(prop.getProperty("browserName"));
	}	

}
