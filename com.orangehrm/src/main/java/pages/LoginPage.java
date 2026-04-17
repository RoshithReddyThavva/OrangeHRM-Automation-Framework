package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Base;

public class LoginPage extends Base {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(name = "username")
	WebElement txtUsername;
	
	@FindBy(css = "input[placeholder='Password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	WebElement btnProfile;
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement btnLogout;
	
	public void login(String username,String password) {
		waitBy(By.name("username"));
		txtUsername.sendKeys(username);
		txtPassword.sendKeys(password);
		btnLogin.click();
	}
	
	public void logout() throws InterruptedException {
		String title = driver.getTitle();
		System.out.println(title);
		waitBy(By.xpath("//p[@class='oxd-userdropdown-name']"));
		btnProfile.click();
		btnLogout.click();
	}
	

}
