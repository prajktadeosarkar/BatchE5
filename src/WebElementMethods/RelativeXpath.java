package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//label[@for='pollanswers-1']")).click();
		Thread.sleep(1000);

		//Xpath to getText
		WebElement poll=driver.findElement(By.xpath("//strong[text()='Community poll']"));
		System.out.println(poll.getText());
		Thread.sleep(1000);

		
		WebElement shoe=driver.findElement(By.xpath("//a[contains(text(),'Apparel & Shoes')]"));
		System.out.println(shoe.getText());
		Thread.sleep(1000);
		
		//xPath  by Group Of Index
		driver.findElement(By.xpath("(//input[@name='pollanswers-1'])[2]")).click();
		
		WebElement laptop = driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../../div[3]/div/span"));
		System.out.println(laptop.getText());
		
//		WebElement laptop = driver.findElement(By.xpath("//a[@href='/141-inch-laptop']/../following-sibling::div/div[3]/div/span"));
//		System.out.println(laptop.getText());
		Thread.sleep(3000);
		driver.close();
	}

}
