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

public class EditContactFunctionality extends Basedetails {
	

	@Test(priority=16)
	public void editoldcontact() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//td[text()='new User101']")).click();
		driver.findElement(By.xpath("//button[@id='edit-contact']")).click();
		Thread.sleep(2000);
		
		WebElement lastname=driver.findElement(By.xpath("//input[@id='lastName']"));
		lastname.clear();
		lastname.sendKeys("user100");
		pd.submitbutton();
		
		Thread.sleep(2000);
		
		AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='user100']")).isDisplayed());
		System.out.println("updated succesfully");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku16.png");
			FileUtils.copyFile(sor,tar);
		}
	
	
	
	@Test(priority=17)
	public void verifycancel() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		WebElement beforeedit=driver.findElement(By.xpath("//td[text()='new user102']"));
		beforeedit.click();
		driver.findElement(By.xpath("//button[@id='edit-contact']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@id='cancel']")).click();
		
		Thread.sleep(2000);
		
		WebElement afteredit = driver.findElement(By.xpath("//span[text()='user102']"));
		
		if (beforeedit.equals(afteredit)) {
			System.out.println("changes are not done");
		}else {
			System.out.println("changes made");
		}
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku17.png");
			FileUtils.copyFile(sor,tar);
		
		}
	
	
	
	@Test(priority=18)
	public void verifyvalidation() throws InterruptedException, IOException {
		
			Pathdetails pd=new Pathdetails(driver);
			pd.mailpath("newuser007@gmail.com");
			pd.passwordpath("12345678");
			pd.submitbutton();
			
			driver.findElement(By.xpath("//td[text()='new user101']")).click();
			driver.findElement(By.xpath("//button[@id='edit-contact']")).click();
			WebElement lastname=driver.findElement(By.xpath("//input[@id='lastName']"));
			lastname.clear();
			pd.submitbutton();
			
			AssertJUnit.assertTrue(driver.findElement(By.xpath("//span[text()='Validation failed: lastName: Path `lastName` is required.']")).isDisplayed());
			System.out.println("message is shown");
			 Thread.sleep(2000);
		        WebElement heroku=driver.findElement(By.xpath("//html"));
				File sor=heroku.getScreenshotAs(OutputType.FILE);
				File tar= new File ("./Screenshot/heroku18.png");
				FileUtils.copyFile(sor,tar);
			}
		
	}
	

	
