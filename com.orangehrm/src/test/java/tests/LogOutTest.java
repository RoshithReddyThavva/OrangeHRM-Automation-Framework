package tests;

import base.Base;
import pages.LoginPage;

public class LogOutTest extends Base {

	public static void main(String[] args) throws InterruptedException {
		
		Base.setup();
		
		LoginPage lp = new LoginPage(driver);
		lp.login("Admin","admin123");
		lp.logout();
		
		Base.tearDown();
	}

}
