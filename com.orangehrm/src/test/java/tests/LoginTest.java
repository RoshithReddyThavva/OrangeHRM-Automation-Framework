package tests;


import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;

public class LoginTest extends Base{
	
	@Test
	public void login() {
		
		LoginPage lp = new LoginPage(driver);
		lp.login("Admin", "admin123");
		
	}
	
	@Test
	public void logout() throws InterruptedException {
		LoginPage lp = new LoginPage(driver);
		lp.logout();
	} 
	

}
