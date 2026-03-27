package MultipleElement;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class MultipleElementsFirstWay {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		List<WebElement> community_poll=driver.findElements(By.name("pollanswers-1"));
		
		for(WebElement web:community_poll) {
			web.click();
			Thread.sleep(3000);
			
		}
		driver.close();
	}

}
