package Iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		driver.findElement(By.linkText("Default")).click();
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("admin");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Nested iframe")).click();
		
		
		WebElement frame1=driver.findElement(By.xpath("(//iframe)[1]"));
		WebElement frame2 = driver.findElement(By.xpath("(//div[@class='form_container'])[2]/iframe"));
		driver.switchTo().frame(frame1);
		driver.switchTo().frame(frame2);
		
//		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("admin@gmail.com");
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin");
//		driver.findElement(By.xpath("//input[@id='confirm-password']")).sendKeys("admin");
//		driver.findElement(By.linkText("Sign Up")).click();
//		driver.close();

	}

}
