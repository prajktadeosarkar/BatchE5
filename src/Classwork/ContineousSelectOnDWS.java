package Classwork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ContineousSelectOnDWS {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@href='/digital-downloads']")).click();
		Thread.sleep(1000);
		
		WebElement sorting=driver.findElement(By.id("products-orderby"));
		Select sel=new Select(sorting);
		int i=0;
		List<WebElement> position=sel.getOptions();
		
		for(WebElement web:position) {
			sorting=driver.findElement(By.id("products-orderby"));
			sel=new Select(sorting);
			sel.selectByIndex(i++);
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		driver.close();
	}

}
