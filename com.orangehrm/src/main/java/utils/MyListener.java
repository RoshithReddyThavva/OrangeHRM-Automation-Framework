package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	
	public void onStart(ITestContext context) {
		System.out.println("Test execution is started");
	}
	
	public void onTestStart(ITestResult result) {
	    // not implemented
		System.out.println("Test Start");
	  }
	
	public void onTestSuccess(ITestResult result) {
	    // not implemented
		System.out.println("Test passed");
	  }
	
	public void onTestFailure(ITestResult result) {
	    // not implemented
		System.out.println("Test Failed");
	  }
	
	public void onTestSkipped(ITestResult result) {
	    // not implemented
		System.out.println("Test Skipped");
	  }
	
	public void onFinish(ITestContext context) {
	    // not implemented
		System.out.println("Test Execution is Completed");
	  }
}
