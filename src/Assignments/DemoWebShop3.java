package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

    // 01/10/2025
public class DemoWebShop3 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver chrome=new ChromeDriver();
		chrome.manage().window().maximize();
		Thread.sleep(1000);
		
		chrome.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		chrome.findElement(By.linkText("Gift Cards"));
		Thread.sleep(1000);
		
		chrome.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
		Thread.sleep(1000);
		
		chrome.findElement(By.name("giftcard_2.RecipientName")).sendKeys("Prajkta Deosarkar");
		Thread.sleep(1000);
		
		chrome.findElement(By.name("giftcard_2.RecipientEmail")).sendKeys("prajktadeosarkar09@gmail.com");
		Thread.sleep(1000);
		
		chrome.findElement(By.name("giftcard_2.SenderName")).sendKeys("Prajkta");
		Thread.sleep(1000);
		
		chrome.findElement(By.name("giftcard_2.SenderEmail")).sendKeys("prajktadeosarkar09@gmail.com");
		Thread.sleep(1000);

		chrome.findElement(By.name("giftcard_2.Message")).sendKeys("Hello guy's");
		Thread.sleep(1000);

		chrome.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		Thread.sleep(1000);

		chrome.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(1000);
		
		chrome.findElement(By.cssSelector(".button-1.add-to-cart-button")).click();
		Thread.sleep(5000);
		
	    chrome.findElement(By.className("cart-label")).click();
		Thread.sleep(1000);
		
		
         chrome.findElement(By.name("removefromcart")).click();
         Thread.sleep(1000);
         
         chrome.findElement(By.name("updatecart")).click();
         Thread.sleep(1000);

		
		 chrome.close();
	}

}
