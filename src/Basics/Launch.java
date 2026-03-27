package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	public static void main(String[] args) throws InterruptedException {
		//Open the browser
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver= new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//enter into DWS
		driver.get("https://www.nopcommerce.com/");
		 
		//Close the browser
		Thread.sleep(5000);
		driver.close();
		driver.quit();

	}

}
