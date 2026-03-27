package CalendarPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AgodaApplication {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.agoda.com/");
		Thread.sleep(1000);
		driver.findElement(By.id("check-in-box")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//span[@data-selenium-date='2025-11-08']")).click();
		
	}
	
	

}
