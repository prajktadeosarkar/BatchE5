package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindMultipleElements2 {

//	Write a Script for DWS Application
//	1) Open the Browser
//	2) Maximize Browser
//	3) Enter into DWS site
//	4) Click digital downloads 
//	5) Add all the products inside the shopping cart
//	6) Remove only the product which is having highest price 
//	7) Verify the Product is it removed from the cart successfully 
//	8) Close the browsers

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		List<WebElement> digital_download=driver.findElements(By.xpath("(//a[@href='/digital-downloads'])[2]"));
		for(WebElement web:digital_download) 
		{
			web.click();
			Thread.sleep(1000);
			
		}
		
		driver.close();
		
	
	}

}
