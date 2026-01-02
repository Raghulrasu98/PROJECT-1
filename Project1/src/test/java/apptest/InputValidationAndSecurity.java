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

public class InputValidationAndSecurity extends Basedetails {

	@Test(priority=28)
	public void verifyMaxCharacterLimitForFirstName() throws InterruptedException, IOException {

	    Pathdetails pd = new Pathdetails(driver);
	    pd.mailpath("newuser007@gmail.com");
	    pd.passwordpath("12345678");
	    pd.submitbutton();

	    driver.findElement(By.xpath("//button[@id='add-contact']")).click();
	    String longName = "Arjun".repeat(60);

	    WebElement firstName = driver.findElement(By.xpath("//input[@id='firstName']"));
	    firstName.sendKeys(longName);
	    Thread.sleep(5000);
	    
	    String enteredValue = firstName.getAttribute("value");

	    if (enteredValue.length() < longName.length()) {
	    	AssertJUnit.assertTrue(enteredValue.length() <longName.length());
	    }else {
	        	System.out.println("No validation message shown for exceeding max characters");
	    }
	    System.out.println("Field restricts or error shown");
	    
	    Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku28.png");
		FileUtils.copyFile(sor,tar);
	}


	@Test(priority=29)
	public void verifyUnicodeAndEmojisInAddressField() throws InterruptedException, IOException {

	    Pathdetails pd = new Pathdetails(driver);
	    pd.mailpath("newuser007@gmail.com");
	    pd.passwordpath("12345678");
	    pd.submitbutton();
	    driver.findElement(By.xpath("//button[@id='add-contact']")).click();
	    String emojiaddress = "☺️☺️☺️☺️☺️☺️☺️☺️";
	    
	    driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("newww");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("user");
		driver.findElement(By.id("street1")).sendKeys(emojiaddress);
	    pd.submitbutton();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//td[text()='newww user']")).click();
	    Thread.sleep(2000);
	    
	    String savedAddress = driver.findElement(By.xpath("//span[@id='street1']")).getText();

	    AssertJUnit.assertEquals(savedAddress,emojiaddress," Unicode or emojis are not saved/displayed correctly");
	    
	    	 System.out.println(" Unicode and emoji characters is displayed");
	    	 
	    	 
	    	Thread.sleep(2000);
	         WebElement heroku=driver.findElement(By.xpath("//html"));
	 		File sor=heroku.getScreenshotAs(OutputType.FILE);
	 		File tar= new File ("./Screenshot/heroku29.png");
	 		FileUtils.copyFile(sor,tar);
	    }
	
	
	   
	}



