package Shoppersstack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shoppersstack {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		
		for (int i = 1; i < 5; i++) {
			driver.get("https://shoppersstack.com/");
			Thread.sleep(10000);
			
			driver.findElement(By.id("loginBtn")).click();
			Thread.sleep(2000);
			
		}


			
		
		
	}

}
