package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.Base;

public class AddEmployeePage {
	WebDriver driver;

	public AddEmployeePage(WebDriver driver) {
		this.driver = driver;
	}

	public void addEmployee() throws InterruptedException {

		Base.waitBy(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']"));

		driver.findElement(By.linkText("Add Employee")).click();

		Base.waitBy(By.xpath("//button[normalize-space()='Save']"));
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("John");
		driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys("Wick");
		driver.findElement(By.cssSelector("input[class='oxd-input oxd-input--active']")).sendKeys("0717");
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
		Thread.sleep(10000);
		String employeeName = driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 --strong']")).getText();
		
		Assert.assertEquals(employeeName, "John Wick");
		
	}
}
