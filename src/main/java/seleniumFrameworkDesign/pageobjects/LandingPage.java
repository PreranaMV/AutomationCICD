package seleniumFrameworkDesign.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumFrameworkDesign.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	//Should not hold any data
	//Page object Classes should only focus on elements and Actions
	
    WebDriver driver;

	public LandingPage(WebDriver driver)
	{
		super(driver); // we can send variables from child to parent, 
		               // here sending the driver from child:landing page to parent:Abstract Components.
		               // First taking the driver from test to page object classes
		               // and from page object/page object classes to Abstract Components
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//Page Factory
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email, String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String getErrorMessage()
	{
		
		//Enter the Command: Type the following code into the console and press
		//Enter:javascriptsetTimeout(function(){ debugger; }, 5000);
		//Use code with caution.Trigger the Element: You now have 5 seconds to go back to the webpage 
		//and trigger the element you want to see (e.g., hover over a menu).
		//Inspect: After 5 seconds, the browser will hit the debugger; 
		//statement and pause all JavaScript execution. 
		//The page will freeze, allowing you to switch to the Elements tab and inspect the now-frozen popup.
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
		
		
	}
}
