package MultipleElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElementFirstWay2 {

	private static final WebElement WebElement = null;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
	
	 List<WebElement> link=driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		for(WebElement web:link) {
			web.click();
			driver.navigate().back();
		}
		Thread.sleep(2000);
		driver.close();
	}

}
