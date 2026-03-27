package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	public static WebDriver driver=null;


		public static void preCondition() throws InterruptedException
		{
			driver =new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://demowebshop.tricentis.com/");
		}
		public static void login() throws InterruptedException {
			
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys("prajktadeosarkar09@gmail.com");
			driver.findElement(By.id("Password")).sendKeys("praju@123");
			driver.findElement(By.id("RememberMe")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		}
		
		public static void logout() {
			
			driver.findElement(By.linkText("Log out")).click();
			
		}
		public static void postCondition()
		{
			driver.close();
		}
		
		public static void postCondition2()
		{
			driver.quit();
		}
		public static void scrollUp() {
			// TODO Auto-generated method stub
			
		}
		public static void verifyUrl() {
			// TODO Auto-generated method stub
			
		}
		public static void scrollDown() {
			// TODO Auto-generated method stub
			
		}
		
	}


