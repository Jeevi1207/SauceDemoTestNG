package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")
	WebElement txtuname;
	
	@FindBy(id="password")
	WebElement txtPassword;
	
	@FindBy(id="login-button")
	WebElement btnLogin;
	
	@FindBy(xpath="//span[text()='Products']")
	WebElement headerProductsPage;
	
	public void setUserName(String name)
	{
		txtuname.clear();
		txtuname.sendKeys(name);	
	}
	public void setPassword(String pwd)
	{
		txtPassword.clear();
		txtPassword.sendKeys(pwd);	
	}
	public void clickLogin()
	{
		btnLogin.click();	
	}
	
	public void ProductPageValidation()
	{
	 Assert.assertEquals(headerProductsPage.getText(), "Products");
	}

	
	
}
