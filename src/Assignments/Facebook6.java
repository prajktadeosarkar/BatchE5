package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook6 {

//	Write a Script for Facebook Applicatio
//	1) Open the Browser
//	2) Maximize the Browser
//	3) Enter into Facebook Landing Page
//	4) Click create new account button
//	5) Fill all the details of sign up page
//	6) Close the Broswer


	public static void main(String[] args) throws InterruptedException {

		WebDriver facebook=new ChromeDriver();
		facebook.manage().window().maximize();
		Thread.sleep(1000);
		
		facebook.navigate().to("https://www.facebook.com/");
		Thread.sleep(1000);
		
		facebook.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
		Thread.sleep(1000);
		
		facebook.findElement(By.xpath("//input[contains(@id,'u_0_8_')]")).sendKeys("Prajkta");
		Thread.sleep(1000);
		

		facebook.findElement(By.xpath("//input[contains(@id,'u_0_a_')]")).sendKeys("Deosarkar");
		Thread.sleep(1000);
		
		facebook.findElement(By.xpath("//select[@id='day']/option[@value='14']")).click();
		Thread.sleep(1000);

	    facebook.findElement(By.xpath("//select[@id='month']/option[@value='9']")).click();
	    Thread.sleep(1000);

	    facebook.findElement(By.xpath("//select[@id='year']/option[@value='2003']")).click();
	    Thread.sleep(1000);

	    facebook.findElement(By.xpath("(//input[@class='_8esa'])[1]")).click();
	    Thread.sleep(1000);

	    facebook.findElement(By.xpath("//input[contains(@id,'u_0_h_')]")).sendKeys("9665280066");
	    Thread.sleep(1000);

	    facebook.findElement(By.xpath("//input[contains(@id,'password_step_input')]")).sendKeys("praju@42");
		Thread.sleep(3000);
		facebook.close();
	}

}
