package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.name("q")).sendKeys("Mobile");
		Thread.sleep(1000);
		
		driver.findElement(By.className("button-1")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(3000);
		driver.close();
	}
}
