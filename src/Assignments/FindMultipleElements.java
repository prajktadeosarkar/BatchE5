package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindMultipleElements {


//	Write a Script for DWS Application
//	1) Open the Browser
//	2) Maximize Browser
//	3) Enter into DWS site
//	4) Click all the Ecommerce links which is present in the footer section -> 5 Elements
//	5) Close the Browser
//
//	Condition : 
//	Do the task with findElements


	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		List<WebElement> listbox=driver.findElements(By.xpath("(//li[@class='inactive'])[5]"));
		for(WebElement web:listbox)
		{
			web.click();
			Thread.sleep(1000);
			
		}
		
		driver.close();
		
		
	}

}
