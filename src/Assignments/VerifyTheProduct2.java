package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTheProduct2 {

//	Write a script for DWS site
//	1) Open the Brower
//	2) Maximize the Browser
//	3) Enter into DWS Site
//	4) Click Digital Download
//	5) After Clicking Add all the products inside shopping cart
//	6) After Adding Remove 3rd Album product in the shopping cart
//	7) Verfiy wether the product is successfully removed from the shopping cart or not
//	8) Close the Browser.


	public static void main(String[] args) throws InterruptedException {

      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.navigate().to("https://demowebshop.tricentis.com/");
      
      driver.findElement(By.linkText("Digital downloads")).click();
      Thread.sleep(1000);

      driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
      Thread.sleep(1000);

      driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
      Thread.sleep(1000);

      driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
      Thread.sleep(1000);

      driver.findElement(By.className("cart-label")).click();
      Thread.sleep(1000);

      
      driver.findElement(By.xpath("(//input[@name='removefromcart'])[4]")).click();
      driver.findElement(By.cssSelector("button-2 update-cart-button")).click();
      
      
      Thread.sleep(3000);
      driver.close();
	}

}
