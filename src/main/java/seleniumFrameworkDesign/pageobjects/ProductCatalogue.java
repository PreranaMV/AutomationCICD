package seleniumFrameworkDesign.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import seleniumFrameworkDesign.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

    WebDriver driver;

	public ProductCatalogue(WebDriver driver)
	{
		super(driver); //Every child should serve its parent
		               //Every child class should send driver to parent Abstract Component.
		               //Otherwise error is thrown
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	By productsBy = By.cssSelector(".mb-3");
	By addtoCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productsBy);
		return products;
	}
	;
    public WebElement getProductByName(String productName)
    {

		WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b"))
				.getText().equals(productName)).findAny().orElse(null);
		return prod;
    }
    
    public void addProductToCart(String productName)
    {

    	
		getProductByName(productName).findElement(addtoCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
    }
}
