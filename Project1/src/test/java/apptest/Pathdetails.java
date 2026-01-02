package apptest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Pathdetails {
	
	WebDriver driver;
	
	By email=By.xpath("//input[@id='email']");
	By password=By.xpath("//input[@id='password']");
	By submit=By.xpath("//button[@id='submit']");
	By signup=By.xpath("//button[@id='signup']");
	By logout=By.xpath("//button[@id='logout']");

	
	public Pathdetails(WebDriver driver) {
		this.driver= driver;
	}
	
	public void mailpath(String mailid) {
		driver.findElement(email).sendKeys(mailid);
	}
	public void passwordpath(String userpassword) {
		driver.findElement(password).sendKeys(userpassword);
	}
	public void submitbutton() {
		driver.findElement(submit).click();
	}
	public void signupbutton() {
		driver.findElement(signup).click();
	}
	public void logoutbutton() {
		driver.findElement(logout).click();
	}

}