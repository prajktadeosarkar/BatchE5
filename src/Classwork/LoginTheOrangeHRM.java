package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTheOrangeHRM {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--main.orangehrm-login-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Search']"));
		Thread.sleep(3000);
		WebElement admin=driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
		if (admin.isDisplayed()) {
			
			System.out.println("It is displayed");
		} else {

			driver.close();
			throw new Exception("is not displayed");
		}
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Logout"));
		Thread.sleep(2000);
		driver.close();

	}

}
