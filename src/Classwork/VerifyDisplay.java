package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyDisplay {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement register=driver.findElement(By.className("ico-register"));
		//register.click();
		
		if (register.isDisplayed()) {
			
			register.click();
			System.out.println("Pass");
		} else {
			driver.close();
			throw new Exception("Register is not displayed and TestCase fail");

		}
		driver.close();
	}

}
