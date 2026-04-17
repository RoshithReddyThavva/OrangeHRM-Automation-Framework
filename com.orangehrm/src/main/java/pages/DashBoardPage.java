package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;

public class DashBoardPage {

	WebDriver driver;

	public DashBoardPage(WebDriver driver) {
		this.driver = driver;
	}

	public void goToAddEmployee() {
		Base.waitBy(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']"));

		List<WebElement> listOffunctions = driver
				.findElements(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']"));

		for (WebElement wb : listOffunctions) {
			if (wb.getText().equalsIgnoreCase("PIM")) {
				wb.click();
				break;
			}
		}
	}

	public void goToEmployeeList() {
		Base.waitBy(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']"));

		List<WebElement> listOffunctions = driver
				.findElements(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']"));

		for (WebElement wb : listOffunctions) {
			if (wb.getText().equalsIgnoreCase("PIM")) {
				wb.click();
				break;
			}
		}
	}

}
