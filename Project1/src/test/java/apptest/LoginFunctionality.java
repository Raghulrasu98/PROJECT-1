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


public class LoginFunctionality extends Basedetails  {
	
	@Test(priority=1)
	public void validlogin() throws IOException, InterruptedException  {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		 AssertJUnit.assertTrue(driver.getTitle().contains("Contact List"));
	        System.out.println("Login with valid credentials passed");
	        
	        Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku1.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=2)
	public void invalidlogin() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("wrongpassword");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Incorrect username or password']")).isDisplayed());
		 System.out.println("Login using invalid credentials passed");
		 
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku2.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=3)
	public void emptylogin() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("");
		pd.passwordpath("");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Incorrect username or password']")).isDisplayed());
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku3.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=4)
	public void invalidemail() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("user.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		 AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Incorrect username or password']")).isDisplayed());
		 System.out.println("Invalid email is given");
		 
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku4.png");
			FileUtils.copyFile(sor,tar);
		           
	}
	
	@Test(priority=5)
    public void verifyPasswordMasked() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
        String type = driver.findElement(By.id("password")).getAttribute("type");

        AssertJUnit.assertEquals(type, "password");
        System.out.println("Password is hidden");
        
        Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku5.png");
		FileUtils.copyFile(sor,tar);
     }
	


	
}
