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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumFrameworkDesign.TestComponents.BaseTest;
import seleniumFrameworkDesign.pageobjects.CartPage;
import seleniumFrameworkDesign.pageobjects.CheckoutPage;
import seleniumFrameworkDesign.pageobjects.ConfirmationPage;
import seleniumFrameworkDesign.pageobjects.LandingPage;
import seleniumFrameworkDesign.pageobjects.OrderPage;
import seleniumFrameworkDesign.pageobjects.ProductCatalogue;

public class StandAloneTest_POM extends BaseTest{
	  
	//ammuu@gmail.com
	//Ammuu123
	
	String productName = "ZARA COAT 3";
	
	   @Test(dataProvider="getData", groups={"Purchase"})
	   public void submitOrder(String email, String password, String productName) throws IOException, InterruptedException
	   {

	    
		ProductCatalogue productCatalogue = landingPage.loginApplication(email,password);
		
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		
		String confirmationMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	   
	//to verify ZARA COAT 3 is displaying in the orders page
	   
	  @Test(dependsOnMethods= {"submitOrder"})
	  public void OrderHistoryTest()
	  {
		  //"ZARA COAT 3";
		  
		  ProductCatalogue productCatalogue = landingPage.loginApplication("ammuu@gmail.com","Ammuu123");
		  OrderPage ordersPage = productCatalogue.goToOrdersPage();
		  Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
	  }
	  
	  @DataProvider
	  public Object[][] getData() 
	  {
		  return new Object[][] {{"ammuu@gmail.com","Ammuu123","ZARA COAT 3"},{"ammuu1@gmail.com","Ammuu123","ADIDAS ORIGINAL"}};
	  }
}
