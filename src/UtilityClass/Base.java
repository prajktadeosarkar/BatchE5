package UtilityClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	
	public static ChromeDriver driver = null;

	public static void preCondition() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	
	public static void login()
	{
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("prajktadeosarkar09@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("praju@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void scrollDown()
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		driver.executeScript("window.scrollTo(0,900);");
	}
	
	public static void scrollUp()
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		driver.executeScript("window.scrollBy(0,-500);");
	}
	
	public static void logout()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	
	public static void verifyUrl() throws Exception
	{
		String url="https://demowebshop.tricentis.com/";
		preCondition();
		String actual_url=driver.getCurrentUrl(); 
		
		if(url.equals(actual_url))
		{
			System.out.println("Testcase passed URL is correct");
			
		}
		else
		{
			driver.close();
			throw new Exception("Testcase Failed invlaid URL");
		}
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