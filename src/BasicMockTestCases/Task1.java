package BasicMockTestCases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilityClass.Base;

public class Task1 extends Base {

	public static void main(String[] args) throws Exception {
		Base.verifyUrl();
		Base.login();
		Base.scrollDown();
		driver.findElement(By.xpath("(//div[@class='buttons']/input[@value='Add to cart'])[1]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Prajkta");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("prajkta@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Greetings");
		
		WebElement qnt = driver.findElement(By.xpath("//input[@class='qty-input']"));
		qnt.clear();
		qnt.sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(2000);
		Base.scrollUp();
		driver.findElement(By.xpath("//span[@class='cart-label']")).click();
		
		
		WebElement verify = driver.findElement(By.xpath("(//a[text()='$25 Virtual Gift Card'])[2]"));
		if(verify.isDisplayed())
		{
			System.out.println("Testcase Passed Product Added successfully to Cart");
		}
		else
		{
			throw new Exception("Testcase Failed No Product in Cart");
		}
		
		Base.logout();
		Base.postCondition1();
		Base.postCondition2();
	}

}