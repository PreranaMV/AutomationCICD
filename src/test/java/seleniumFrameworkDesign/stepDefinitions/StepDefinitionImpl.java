package seleniumFrameworkDesign.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import seleniumFrameworkDesign.TestComponents.BaseTest;
import seleniumFrameworkDesign.pageobjects.CartPage;
import seleniumFrameworkDesign.pageobjects.CheckoutPage;
import seleniumFrameworkDesign.pageobjects.ConfirmationPage;
import seleniumFrameworkDesign.pageobjects.LandingPage;
import seleniumFrameworkDesign.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {

	//Use TidyGherkin to generate the Code, just paste the feature file
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$") //Representing Regular Expression
	public void logged_in_username_and_password(String username, String password)
	{
		productCatalogue =  landingPage.loginApplication(username,password);
	}
	
	@When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productName)
	{
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	
	 @When("^Checkout (.+) and submit the order$")
	 public void checkout_and_submit_order(String productName) throws InterruptedException
	 {
		    CartPage cartPage = productCatalogue.goToCartPage();
			Boolean match = cartPage.verifyProductDisplay(productName);
			Assert.assertTrue(match);
			
			CheckoutPage checkoutPage = cartPage.goToCheckout();
			checkoutPage.selectCountry("india");
			confirmationPage = checkoutPage.submitOrder();
	 }
	
	 @Then("{string} message is displayed on ConfirmationPage")
	 public void message_displayed_confirmationPage(String string)
	 {
			String confirmationMessage = confirmationPage.getConfirmationMessage();
			Assert.assertTrue(confirmationMessage.equalsIgnoreCase(string));
			driver.close();
	 }
}
