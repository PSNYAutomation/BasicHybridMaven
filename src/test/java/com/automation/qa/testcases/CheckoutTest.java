package com.automation.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.qa.base.Base;
import com.automation.qa.pages.BooksPage;
import com.automation.qa.pages.ConfirmationPage;
import com.automation.qa.pages.HomePage;
import com.automation.qa.pages.LatestProductPage;
import com.automation.qa.pages.LoginPage;
import com.automation.qa.pages.ShoppingCartPage;

public class CheckoutTest extends Base{

	public WebDriver driver;
	
	LoginPage loginPage;
	HomePage homePage;
	BooksPage booksPage;
	LatestProductPage latestProductPage;
	ShoppingCartPage shoppingCartPage;
	ConfirmationPage confirmationPage;
	
	
	public CheckoutTest(){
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

	@Test(priority = 1)
	public void validateCheckoutOneBook() {		
		//Login Page
		loginPage = new LoginPage(driver);
		loginPage.completeLogin(prop.getProperty("validName"), prop.getProperty("validPassword"));	
		
		//Home Page
		//click on Books tab
		homePage = new HomePage(driver);
		homePage.clickOnBookTab();	
		
		//Books page
		//click on Paperback 
		booksPage = new BooksPage(driver);
		booksPage.clickOnPaperback();		
		//click on Miracle Morning book 
		booksPage.clickOnMiracleMoringBook();		
		
		//Latest Products Page 
		latestProductPage = new LatestProductPage(driver);
		//Click on Add to Cart Button 
		latestProductPage.clickOnAddToCart();		
		
		//Shopping Cart Page 
		shoppingCartPage = new ShoppingCartPage(driver);
		//click on Checkout button
		shoppingCartPage.clickOnCheckoutButton();		
		
		//Confirmation Page 
		confirmationPage = new ConfirmationPage(driver);
		//click on Confirm Order 
		confirmationPage.clickOnConfirmOrderButton();
		
		String actualConfirmationMessage = confirmationPage.getConfirmation();
		String expectedConfirmationMessage ="CHECKOUT CONFIRMATION";
		Assert.assertEquals(actualConfirmationMessage, expectedConfirmationMessage, "Order was not confirmed!");
	}
	
	@Test(priority = 2)
	public void validateCheckoutFragrance() {
		
		//Login Page
		driver.findElement(By.name("loginname")).sendKeys(prop.getProperty("validName"));
		driver.findElement(By.name("password")).sendKeys(prop.getProperty("validPassword"));
		driver.findElement(By.xpath("//button[@title='Login']")).click();

		//MyAccount Page
		//click on Fragrance tab
		 driver.findElement(By.xpath("(//a[contains(text(),'Fragrance')])[2]")).click();
		//Fragrance page
		//click on Men 
		driver.findElement(By.xpath("(//a[contains(text(),'Men')])[4]")).click();
		
		//click on $88 BVLGARI Fragrance  
		driver.findElement(By
		.xpath("(//a[text()='Pour Homme Eau de Toilette'])[2]"))
		.click();
		
		//latest Products
		//Click on Add to Cart Button 
		driver.findElement(By.xpath("//a[@class='cart']")).click();
		
		//Shopping cart page 
		//click on Checkout button
		driver.findElement(By.id("cart_checkout1")).click();
		
		//Checkout Confirmation page 
		//click on Confirm Order 
		driver.findElement(By.xpath("//button[@title='Confirm Order']")).click();
		
		//order processing page 		
		String actualConfirmationMessage = driver.findElement(By.xpath("//span[@class='maintext']")).getText();
		String expectedConfirmationMessage ="CHECKOUT CONFIRMATION";
		//String expectedConfirmationMessage =" Your Order Has Been Processed!";
		Assert.assertEquals(actualConfirmationMessage, expectedConfirmationMessage, "Order was not confirmed!");

	}
	
	
	@Test(priority = 3, dependsOnMethods= {"validateCheckoutFragrance", "validateCheckoutOneBook"})
	public void validateCheckoutMakeup() {
		
		//Login Page
		driver.findElement(By.name("loginname")).sendKeys(prop.getProperty("validName"));
		driver.findElement(By.name("password")).sendKeys(prop.getProperty("validPassword"));
		driver.findElement(By.xpath("//button[@title='Login']")).click();

		//MyAccount Page
		//click on Makeup tab
		 driver.findElement(By.xpath("(//a[contains(text(),'Makeup')])[2]")).click();
		//Makeup page
		//click on Face 
		driver.findElement(By.xpath("(//a[contains(text(),'Face')])[4]")).click();
		
		//click on Delicate Oil Free Powder  
		driver.findElement(By.xpath("//a[text()='Delicate Oil-Free Powder Blush']")).click();
		
		//Latest Products page
		//Click on Add to Cart Button 
		driver.findElement(By.xpath("//a[@class='cart']")).click();
		
		//Shopping cart page 
		//click on Checkout button
		driver.findElement(By.id("cart_checkout1")).click();
		
		//Checkout Confirmation page 
		//click on Confirm Order 
		driver.findElement(By.xpath("//button[@title='Confirm Order']")).click();
		
		//order processing page 		
		String actualConfirmationMessage = driver.findElement(By.xpath("//span[@class='maintext']")).getText();
		String expectedConfirmationMessage ="CHECKOUT CONFIRMATION";
		//String expectedConfirmationMessage =" Your Order Has Been Processed!";
		Assert.assertEquals(actualConfirmationMessage, expectedConfirmationMessage, "Order was not confirmed!");

	}

	
	
	
	

}
