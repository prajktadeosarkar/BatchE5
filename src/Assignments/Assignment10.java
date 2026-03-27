package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment10 {
		
		public static void main(String[] args) throws Exception {
			// TODO Auto-generated method stub

			
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@placeholder='Search']"));
			WebElement sd=driver.findElement(By.xpath("//ul[@class='oxd-main-menu']/li/a[1]"));
			if(sd.isDisplayed())
			{
				System.out.println("It is displayed");
			}
			else
			{
				driver.close();
				throw new Exception("It is not displayed");
			}
			Thread.sleep(000);
			driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
			Thread.sleep(2000);
			driver.findElement(By.linkText("Logout")).click();
			Thread.sleep(4000);
			
			
			driver.close();
		}

	}
