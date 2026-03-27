package ScreenShot;



import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ShopersStack {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.id("men")).click();
		try {
			driver.findElement(By.xpath("//div[contains(@class,'MuiPaper-root')]"));
			System.out.println("Product is found and TestCase pass");
			
		} catch (Exception e) {
			String name="ShoppersStackMen";
			LocalDateTime date=LocalDateTime.now();
			String time=date.toString().replace(":", "-");
			String fileName=name+time;
			TakesScreenshot ts=(TakesScreenshot) driver;
			Thread.sleep(1000);
			File from=ts.getScreenshotAs(OutputType.FILE);
			File to=new File("D:\\SeleniumScreenShot\\"+fileName+".png");
			FileHandler.copy(from,to);
			driver.close();
			throw new Exception("product is not found and testCase fail");
		}
		driver.close();

		
	}

}
