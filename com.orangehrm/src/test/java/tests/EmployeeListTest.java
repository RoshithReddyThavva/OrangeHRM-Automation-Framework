package tests;

import base.Base;
import pages.DashBoardPage;
import pages.LoginPage;

public class EmployeeListTest extends Base{

	public static void main(String[] args) throws InterruptedException {
		
		Base.setup();
		
		LoginPage lp = new LoginPage(driver);
		lp.login("Admin","admin123");
		
		DashBoardPage dp = new DashBoardPage(driver);
		dp.goToEmployeeList();
		
		
	}
	
}
