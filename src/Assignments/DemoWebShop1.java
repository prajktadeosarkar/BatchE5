package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
	
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("FirstName")).sendKeys("Prajkta");
		Thread.sleep(2000);
		
		driver.findElement(By.id("LastName")).sendKeys("Deosarkar");
		Thread.sleep(2000);
		
		driver.findElement(By.id("Email")).sendKeys("prajktadeosarkar09@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.id("Password")).sendKeys("praju@123");
		Thread.sleep(1000);
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys("praju@123");
		Thread.sleep(1000);
		
		driver.findElement(By.id("register-button")).click();
        Thread.sleep(3000);
		driver.close();

	}

}
