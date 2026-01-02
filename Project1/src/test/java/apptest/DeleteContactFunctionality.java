package apptest;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class  DeleteContactFunctionality extends Basedetails{
	
	@Test(priority=19)
	public void contactdelete() throws InterruptedException ,IOException{
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//td[text()='new user101']")).click();
		driver.findElement(By.xpath("//button[@id='delete']")).click();
		driver.switchTo().alert().accept();
		
		System.out.println("contact removed successfully");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku19.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=20)
	public void alertpopup() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		driver.findElement(By.xpath("//td[text()='new user102']")).click();
		driver.findElement(By.xpath("//button[@id='delete']")).click();
		Alert alert=driver.switchTo().alert();
		String alerttext= alert.getText();
		AssertJUnit.assertTrue(alerttext.toLowerCase().contains("delete"));		
		System.out.println("alert textis poped up");
		alert.accept();
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku20.png");
			FileUtils.copyFile(sor,tar);
	}
	
	@Test(priority=21)
	public void confirmdeletion() throws InterruptedException, IOException {
		Pathdetails pd=new Pathdetails(driver);
		pd.mailpath("newuser007@gmail.com");
		pd.passwordpath("12345678");
		pd.submitbutton();
		
		String contactname="new user102";
		
		driver.findElement(By.xpath("//td[text()='"+contactname+"']")).click();
		driver.findElement(By.xpath("//button[@id='delete']")).click();
		driver.switchTo().alert().accept();
		
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		List<WebElement> deletedcontact = driver.findElements(By.xpath("//td[text()='"+contactname +"']"));
		
		AssertJUnit.assertTrue(deletedcontact.isEmpty());
		System.out.println("contact is deleted");
		
		 Thread.sleep(2000);
	        WebElement heroku=driver.findElement(By.xpath("//html"));
			File sor=heroku.getScreenshotAs(OutputType.FILE);
			File tar= new File ("./Screenshot/heroku21.png");
			FileUtils.copyFile(sor,tar);
		
	}
}
