package Iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleFrame {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://demo.automationtesting.in/Frames.html");
	    
	   // driver.switchTo().frame(0); //id is faster as compare to String
	   // driver.switchTo().frame("singleframe"); 
	    WebElement web = driver.findElement(By.id("singleframe"));
	    driver.switchTo().frame(web);
	    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Prajkta");
	    Thread.sleep(3000);
	    driver.close();
	}

}
