package Classwork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ORoperator {

	public static void main(String[] args) throws InterruptedException {

		
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--headless");
		
		ChromeDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//List<WebElement> ecommerce=driver.findElements(By.xpath("//a[@target='_blank' or text()='RSS']"));
		//List<WebElement> ecommerce=driver.findElements(By.xpath("//a[@target='_blank' and not(text()='Twitter')]"));
		//List<WebElement> ecommerce=driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a[not(text()='RSS)]"));
		List<WebElement> ecommerce=driver.findElements(By.cssSelector("div[class='column follow-us']>ul>li>a"));//forward traversing css selector

		
	     for(WebElement web:ecommerce) {
	    	 
	    	 System.out.println(web.getText());
	    	 Thread.sleep(2000);
	     }
	     
//	     #concentrating on multiple element
//	     Usage of and,or,not operator
//	     1) and>specification
//       2) or>include
//       3)not> exclude
	     
	     //TRAVERSING
	}

}
