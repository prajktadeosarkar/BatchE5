package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass2 {
	
	public static WebDriver driver=null;
	
	public static void preCondition() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");	
	}
	public static void login() {
		
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("prajktadeosarkar09@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("praju@123");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}
//	public static void verifyIsDisplayed() {
//		
//		WebElement registerLink=driver.findElement(By.className("ico-register"));
//		registerLink.isDisplayed();
//		System.out.println("Register link is displaying on homepage");
//	}
	public static void logout() {
		
		driver.findElement(By.id("ico-logout")).click();
	}
	public static void postCondition1()
	{
		driver.close();
	}
	
	public static void postCondition2()
	{
		driver.quit();
	}
	

}
