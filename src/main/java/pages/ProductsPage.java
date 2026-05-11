package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductsPage {
	WebDriver driver;

	public ProductsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement BachpackAddToCart;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement BtnAddtoCart;
	
	@FindBy(xpath="//span[normalize-space()='Your Cart']")
	WebElement HeaderYoutCart;
	
	public void productAdd()
	{
		BachpackAddToCart.click();
	}

	public void AddtoCart()
	{
		BtnAddtoCart.click();
	}
	public void YourCartHeaderValidation()
	{
		 Assert.assertEquals(HeaderYoutCart.getText(), "Your Cart");

	}
	

}

