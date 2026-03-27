package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.BaseClass2;

public class VerifyRegisterLink extends BaseClass2 {

	public static void main(String[] args) throws Exception {

		preCondition();
		Thread.sleep(2000);
		login();
		WebElement registerLink=driver.findElement(By.className("ico-register"));
		Thread.sleep(2000);
		if (registerLink.isDisplayed()) {
			
			     System.out.println("RegisterLink is displayed");
		} else {

			postCondition1();
			throw new Exception("RegisterLink is not displayed");
		}
		logout();
		Thread.sleep(3000);
		postCondition2();
	
	}

}
