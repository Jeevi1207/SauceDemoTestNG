package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YourCart
{
	WebDriver driver;
	public YourCart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//button[@id='checkout']")
	WebElement btnCheckout;
	
	@FindBy(xpath="//span[normalize-space()='Checkout: Your Information']")
	WebElement headerCheckout;
	
	
	
	
	public void checkout()
	{
		btnCheckout.click();
	}
	
	public void HeaderCheckOutValidation()
	{
		 Assert.assertEquals(headerCheckout.getText(), "Your Cart");

	}
	
	

	
}
