package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

   // 01/10/2025
public class DemoWebShop2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
			
		String exc=driver.findElement(By.cssSelector("[for='pollanswers-1']")).getText();
		System.out.println(exc);
		
		String good =driver.findElement(By.cssSelector("[for='pollanswers-2']")).getText();
		System.out.println(good);
		
		String poor=driver.findElement(By.cssSelector("[for='pollanswers-3']")).getText();
		System.out.println(poor);
		
		String bad=driver.findElement(By.cssSelector("[for='pollanswers-4']")).getText();
		System.out.println(bad);
		
		Thread.sleep(3000);
		driver.close();
	}

}
