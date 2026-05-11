package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pages.CheckOut;
import pages.LoginPage;
import pages.ProductsPage;
import pages.YourCart;

public class LoginTest extends BasePage{
	WebDriver driver;
	BasePage bp;
	LoginPage lp;
	ProductsPage pp;
	YourCart yc;
	CheckOut co;
	
	
	@Test(prioeity=2)
	public void Login()
	{
		 bp=new BasePage(driver);
		 lp=new LoginPage();
		 pp=new ProductsPage();
		 yc=new YourCart();
		 
		
		 bp.setUp();
		 lp.setUserName("standard_user");
		 lp.setPassword("secret_sauce");
		 lp.clickLogin();
		 lp.ProductPageValidation();
	}
		 
		 
		 @Test(priority=2)
		 public void AddToCart()
		 {
		 pp.productAdd();
		 pp.AddtoCart();
		 pp.YourCartHeaderValidation();
		 
		 yc.checkout();
		 }

		 @Test(priority=3)
		 public void Checkout()
		 {
		 co.setFName("John");
		 co.setLName("Tom");
		 co.setPostalCode(123456);
		 co.SubmitContinue();
		 }
		 
		 
		 
			
			
			
			
			
			
		 
	}
	


