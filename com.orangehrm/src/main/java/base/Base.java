package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base {

	protected static WebDriver driver;
	
	@BeforeTest
	public static void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	public static void waitBy(By by) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(50));
		w.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	
	@AfterTest
	public static void tearDown() {
		driver.quit();
	}

}
