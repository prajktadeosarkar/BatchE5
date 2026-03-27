package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTheTextField {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		String data="Selenium";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement searchfield=driver.findElement(By.id("small-searchterms"));
		searchfield.sendKeys(data);
		String currentData=searchfield.getAttribute("value");
		if (data.equals(currentData)) {
			
			System.out.println("both are equal and testCase pass");
		} else {

			driver.close();
			throw new Exception("both are not equal and testCase fail");
		}
		driver.close();
	}

}
