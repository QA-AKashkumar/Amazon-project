package Base3;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class Baseclass {
	

	public static WebDriver driver; 
		@BeforeMethod
		
		public void  LaunchBrowser()  throws Exception {
	
			
			driver=new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.navigate().refresh();
			driver.navigate().to("https://www.amazon.in");
			
		
		}
		@AfterMethod
		public void  TeardownBrowser() {
			driver.quit();
		}
		
	





}
