package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class DemoWebShop6 {

		
//			Write a script for DWS site
//			1) Open the Browser
//			2) Maximize the Browser
//			3) Enter Home Page
//			4) Click Digital Downloads
//			5) Read the price of all the products in Digital Downloads By using dependent and Independent Xpath.
//			6) Close the Browser

	public static void main(String[] args) throws InterruptedException {
		     
	WebDriver demo=new ChromeDriver();
	demo.manage().window().maximize();
	Thread.sleep(1000);
				
	demo.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
				
	demo.findElement(By.xpath("(//li[@class='inactive'])[5]")).click();
	Thread.sleep(1000);
	
	WebElement price1= demo.findElement(By.xpath("//a[@href='/album-3\']/../following-sibling::div[3]/div/span"));
	System.out.println(price1.getText());
	Thread.sleep(1000);

	
	WebElement price2= demo.findElement(By.xpath("//a[@href='/music-album-1\']/../following-sibling::div[3]/div/span"));
	System.out.println(price2.getText());
	Thread.sleep(1000);
	
	WebElement price3= demo.findElement(By.xpath("//a[@href='/music-2\']/../../div[3]/div/span"));
	System.out.println(price3.getText());
	Thread.sleep(3000);

	demo.close();
			

		

	}

}
