package base;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;



public class BaseTest {

    public WebDriver driver;

    
   
    @BeforeClass
	@Parameters({"browser","url"})
	void setUp(String br, String url) throws InterruptedException
	{
		switch(br.toLowerCase())
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser"); return;

		}
		driver.get("url");	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
    
    @AfterClass
    void tearDown()
    {
    	driver.quit();
    }
}