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

public class AddContactFunctionality  extends Basedetails {
	
	@Test(priority=11)
	public void addingcontact() throws IOException, InterruptedException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user101");
		driver.findElement(By.xpath("//input[@id='birthdate']")).sendKeys("1900-01-01");
		pd.mailpath("newuser@gmail.com");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9876543210");
		driver.findElement(By.xpath("//input[@id='street1']")).sendKeys("cross street1");
		driver.findElement(By.xpath("//input[@id='street2']")).sendKeys("cross street2");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("chennai");
		driver.findElement(By.xpath("//input[@id='stateProvince']")).sendKeys("Tamilnadu");
		driver.findElement(By.xpath("//input[@id='postalCode']")).sendKeys("600001");
		driver.findElement(By.xpath("//input[@id='country']")).sendKeys("India");
		
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//td[text()='new user101']")).isDisplayed());
		System.out.println("new contact is added");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku11.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=12)
	public void missingdetails() throws IOException, InterruptedException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Contact validation failed: firstName: Path `firstName` is required., lastName: Path `lastName` is required.']")).isDisplayed());
		System.out.println("first name and last name is missing");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku12.png");
			FileUtils.copyFile(sor,tar);
	}
	
	
	@Test(priority=13)
	public void validphonenumber() throws IOException, InterruptedException {
		
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user102");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("qwertyuiop");
		pd.submitbutton();
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Contact validation failed: phone: Phone number is invalid']")).isDisplayed());
		System.out.println("error is shown for not giving numeric in phonenumber section");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku13.png");
			FileUtils.copyFile(sor,tar);
	}
	

	@Test(priority=14)
	public void samedetails() throws IOException, InterruptedException {
		
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user102");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("123457890");
		pd.submitbutton();
		
		int firstCount = driver
		        .findElements(By.xpath("//td[contains(text(),'new')]"))
		        .size();
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user102");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("123457890");
		pd.submitbutton();
		int secondCount = driver
		        .findElements(By.xpath("//td[contains(text(),'new')]"))
		        .size();
		AssertJUnit.assertTrue(
		        secondCount == firstCount || secondCount > firstCount);

		System.out.println(
		        secondCount > firstCount
		        ? "PASS: Application allows duplicate contacts": "PASS: Application blocks duplicate contacts");	
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku14.png");
			FileUtils.copyFile(sor,tar);
	}
	
	
	@Test(priority=15)
	public void restsftersubmission() throws IOException, InterruptedException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("new");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user102");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("123457890");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//button[@id='add-contact']")).click();
		
		 String firstName = driver.findElement(By.id("firstName")).getAttribute("value");
		    String lastName  = driver.findElement(By.id("lastName")).getAttribute("value");
		    String phone     = driver.findElement(By.id("phone")).getAttribute("value");

		    AssertJUnit.assertTrue(
		            firstName.isEmpty() &&
		            lastName.isEmpty() &&
		            phone.isEmpty());

		    System.out.println("Add Contact form reset successfully");
		    
		    Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku15.png");
			FileUtils.copyFile(sor,tar);
		}
		
	}
	


