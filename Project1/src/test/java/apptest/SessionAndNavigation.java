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

public class SessionAndNavigation extends Basedetails{
	
	@Test(priority=22)
	public void verifylogout() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		pd.logoutbutton();
		
		AssertJUnit.assertTrue(driver.getTitle().contains("Contact List App"));
		System.out.println("page is redirected to login page");
		
		Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku22.png");
		FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=23)
	public void refresh() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		AssertJUnit.assertTrue(driver.getTitle().contains("Contact List"));
		System.out.println("after refresh page is still in login page");
		
		Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku23.png");
		FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=24)
	public void AccessContactList() throws InterruptedException, IOException  {
		Pathdetails pd=new Pathdetails(driver);
	    driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");
	    pd.logoutbutton();
	    Thread.sleep(5000);
	    AssertJUnit.assertTrue(driver.getTitle().contains("Contact List App"));
		System.out.println("page is directed to login page");
		
		Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku24.png");
		FileUtils.copyFile(sor,tar);
	}
	@Test(priority=25)
	public void navigationafterlogout() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		Thread.sleep(3000);
		pd.logoutbutton();
		Thread.sleep(3000);
		driver.navigate().back();
		
		AssertJUnit.assertFalse(driver.getTitle().contains("Contact List App"));
		System.out.println("session is in login page");
		
		Thread.sleep(2000);
        WebElement heroku=driver.findElement(By.xpath("//html"));
		File sor=heroku.getScreenshotAs(OutputType.FILE);
		File tar= new File ("./Screenshot/heroku25.png");
		FileUtils.copyFile(sor,tar);
		
	}

}
