package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTheProduct1 {

//	Write a script for DWS site 
//	1) Open the Browser
//	2) Maximize the Browser
//	3) Enter into DWS site -> Login
//	4) Add Build your won chip computer product to the Shopping cart by clicking add to cart
//	5) Select all the Higher Configuration
//	6) Processor is fast, Ram-> 8GB, HDD-> 400GB, Software-> Office Suite, Quantity=3 and add to cart
//	7) Enter to product verfiy wether the product is successfully added inside shoping cart or not. Logout
//	8) Close the Browser

	public static void main(String[] args) throws Exception {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);

		driver.findElement(By.id("Email")).sendKeys("prajktadeosarkar09@gmail.com");		
		driver.findElement(By.id("Password")).sendKeys("praju@123");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		driver.findElement(By.linkText("Computers")).click();
		driver.findElement(By.partialLinkText("Desktops")).click();
		driver.findElement(By.linkText("Build your own expensive computer")).click();
		driver.findElement(By.xpath("//input[@id='product_attribute_74_5_26_82']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='product_attribute_74_6_27_85']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='product_attribute_74_3_28_87']")).click();
		Thread.sleep(1000);

		driver.findElement(By.id("product_attribute_74_8_29_89")).click();
		Thread.sleep(1000);

        WebElement qnty=driver.findElement(By.xpath("//input[@id='addtocart_74_EnteredQuantity']"));
        qnty.clear();
        qnty.sendKeys("3");
        
		WebElement addToCart =driver.findElement(By.xpath("//input[@id='add-to-cart-button-74']"));
		Thread.sleep(3000);

//		try {
//			
//			addToCart.click();
//			System.out.println("Product added to the Cart Succcessfully....");
//			driver.close();
//		} catch (Exception e) {
//		
//			System.out.println("Product is not added....");
//			throw new Exception("fail");
//		}
//		
	
		driver.close();
		
	}
}
