package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ShreeSwamiSamarth {
	
	
		public static void main(String[] args) throws IOException {
			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			driver.get("https://www.instagram.com/");
			WebElement giftcart=driver.findElement(By.xpath("//img[@alt='shree_swami_samarth_status7's profile picture']"));
			File from =giftcart.getScreenshotAs(OutputType.FILE);
			File to =new File("D:\\SeleniumScreenShot\\swami.jpg");
			FileHandler.copy(from, to);

			driver.close();
		}

	}


