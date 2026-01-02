package apptest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;


public class Basedetails {

	public WebDriver driver ;

	@BeforeMethod
	public void websitelaunch() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://thinking-tester-contact-list.herokuapp.com/");
		
	}
	
	@AfterMethod
	public void websitedown()  {
		
		driver.quit();
		
	}	

}
