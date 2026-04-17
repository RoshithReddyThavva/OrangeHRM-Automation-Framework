package tests;

import base.Base;
import pages.AddEmployeePage;
import pages.DashBoardPage;
import pages.LoginPage;

public class AddEmployeeTest extends Base {

	public static void main(String[] args) throws InterruptedException {
		
		Base.setup();
		
		LoginPage lp = new LoginPage(driver);
		lp.login("Admin","admin123");
		
		DashBoardPage db = new DashBoardPage(driver);
		db.goToAddEmployee();
		
		AddEmployeePage ae = new AddEmployeePage(driver);
		ae.addEmployee();
	}
	
	

}
