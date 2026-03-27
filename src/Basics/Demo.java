package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.WebElementToJsonConverter;

public class Demo {

	public static void main(String[] args) throws InterruptedException{
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		/*WebElement searchfield =*/ driver.findElement(By.tagName("input")).sendKeys("PlayStation 5");
	    /*searchfield.*/
		//driver.findElement(By.className("ico-register")).click();
		
		driver.findElement(By.className("button-1")).click();
		Thread.sleep(4000);
		driver.close();
		
	}

	
}
