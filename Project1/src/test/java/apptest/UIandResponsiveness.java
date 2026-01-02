package apptest;


import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UIandResponsiveness extends Basedetails{
	

	@Test(priority=26)
	public void verifyContactFormAlignment() throws InterruptedException, IOException{

	    Pathdetails pd = new Pathdetails(driver);
	    pd.mailpath("newuser007@gmail.com");
	    pd.passwordpath("12345678");
	    pd.submitbutton();

	    driver.findElement(By.id("add-contact")).click();

	    WebElement firstName = driver.findElement(By.id("firstName"));
	    WebElement lastName  = driver.findElement(By.id("lastName"));
	    WebElement email     = driver.findElement(By.id("email"));
	    WebElement phone     = driver.findElement(By.id("phone"));
	    WebElement submition = driver.findElement(By.id("submit"));
	    
	    int xFirstName = firstName.getLocation().getX();
	    int xLastName  = lastName.getLocation().getX();
	    int xEmail     = email.getLocation().getX();
	    int xPhone     = phone.getLocation().getX();
	    int xSubmit    = submition.getLocation().getX();
	    int tolerance = 5;

	    AssertJUnit.assertTrue(Math.abs(xFirstName - xLastName) <= tolerance);

	    AssertJUnit.assertTrue(Math.abs(xFirstName - xEmail) <= tolerance);

	    AssertJUnit.assertTrue(Math.abs(xFirstName - xPhone) <= tolerance);

	    AssertJUnit.assertTrue(Math.abs(xFirstName - xSubmit) <= tolerance);

	    System.out.println(" All fields and buttons are properly aligned");
	    
	    Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku26.png");
		FileUtils.copyFile(sor,tar);
	}


	
	@Test(priority=27)
	public void verifyAddContactSuccessMessage() throws InterruptedException, IOException {
 
		Pathdetails pd = new Pathdetails(driver);
	    pd.mailpath("newuser007@gmail.com");
	    pd.passwordpath("12345678");
	    pd.submitbutton();
   
	    driver.findElement(By.id("add-contact")).click();

	    driver.findElement(By.id("firstName")).sendKeys("Test");
	    driver.findElement(By.id("lastName")).sendKeys("User101");
	    pd.mailpath("test101@gmail.com");
	    driver.findElement(By.id("phone")).sendKeys("945678901");
	    pd.submitbutton();
	    Thread.sleep(3000);
	    
	    AssertJUnit.assertTrue(driver.findElement(By.xpath("//td[text()='Test User101']")).isDisplayed());
	    System.out.println("new contact details has been added");
	    
	    Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku27.png");
		FileUtils.copyFile(sor,tar);
	}
}
