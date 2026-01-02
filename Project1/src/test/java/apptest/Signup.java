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

public class Signup extends Basedetails{

	@Test(priority=6)
	public void validinputs() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.signupbutton();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user");
		pd.mailpath("newuser011@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		pd.logoutbutton();
		
		AssertJUnit.assertTrue(driver.getTitle().contains("Contact List App"));
		System.out.println("new account created and forwarded to login page ");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku6.png");
			FileUtils.copyFile(sor,tar);
	}
		
	@Test(priority=7)
	public void exsistingmail() throws InterruptedException, IOException{
		Pathdetails pd=new Pathdetails(driver);
		pd.signupbutton();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user");
		pd.mailpath("newuser009@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Email address is already in use']")).isDisplayed());
		System.out.println("mail id already in use");	
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku7.png");
			FileUtils.copyFile(sor,tar);
	}
		
	@Test(priority=8)
	public void emptyinputs()throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.signupbutton();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='User validation failed: email: Email is invalid, password: Path `password` is required.']")).isDisplayed());
		System.out.println("Required field messages are shown");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku8.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=9)
	public void passwordmissmatch() throws InterruptedException, IOException{
		
		Pathdetails pd=new Pathdetails(driver);
		pd.signupbutton();
		System.out.println("NO OPTION AVAILABLE IN THIS WEBSITE TO CHECK PASSWORD MISSMATCH ");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku9.png");
			FileUtils.copyFile(sor,tar);
	}
	
	
	@Test(priority=10)
	public void validmail()throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.signupbutton();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user");
		pd.mailpath("name@name");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='User validation failed: email: Email is invalid']")).isDisplayed());
		System.out.println("invalid email message is shown");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku10.png");
			FileUtils.copyFile(sor,tar);
	}
	
		
	
}
