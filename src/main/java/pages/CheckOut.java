package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut {
	
	WebDriver driver;

	public CheckOut(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	
	
	@FindBy(id="first-name")
	WebElement fname;
	
	@FindBy(id="last-name")
	WebElement lname;
	
	@FindBy(id="postal-code")
	WebElement pcode;
	
	@FindBy(id="continue")
	WebElement btncontinue;
	
	@FindBy(xpath="//span[normalize-space()='Checkout: Your Information']")
	WebElement headerCheckout;

	public void setFName(String name)
	{
		fname.sendKeys(name);
	}
	
	public void setLName(String name)
	{
		lname.sendKeys(name);
	}
	
	public void setPostalCode(int code)
	{
		pcode.sendKeys(code);
	}
	
	public void SubmitContinue()
	{
		btncontinue.click();
	}
	
	public void CheckoutHeaderValidation()
	{
		 Assert.assertEquals(headerCheckout.getText(), "Your Cart");
			
	}
	
	

}
