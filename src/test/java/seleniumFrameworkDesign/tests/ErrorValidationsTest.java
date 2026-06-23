package seleniumFrameworkDesign.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumFrameworkDesign.TestComponents.BaseTest;
import seleniumFrameworkDesign.pageobjects.CartPage;
import seleniumFrameworkDesign.pageobjects.CheckoutPage;
import seleniumFrameworkDesign.pageobjects.ConfirmationPage;
import seleniumFrameworkDesign.pageobjects.LandingPage;
import seleniumFrameworkDesign.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	//ammuu@gmail.com
	//ammuu1@gmail.com
	//Ammuu123
	   @Test(groups= {"ErrorHandling"})
	   public void LoginErrorValidation() throws IOException
	   {

		//give wrong password
		ProductCatalogue productCatalogue = landingPage.loginApplication("ammuu@gmail.com","u123");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	
	   }
	   
	   @Test
	   public void ProductErrorValidation() throws IOException, InterruptedException
	   {

	    String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("ammuu1@gmail.com","Ammuu123");
		
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	   }
	   
}
