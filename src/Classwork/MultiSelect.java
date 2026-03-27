package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("file:///C:/Users/Prajkta%20Deosarkar/Downloads/demo.html");
		Thread.sleep(2000);
		WebElement multipleSelect=driver.findElement(By.id("multiple_cars"));
		Select sel=new Select(multipleSelect);
		sel.selectByIndex(1);
		Thread.sleep(1000);
		
		sel.selectByValue("bmw");
		Thread.sleep(1000);

		sel.selectByVisibleText("Ford");
		Thread.sleep(1000);
		
		//Deselect by using Index,Value and VisibleText
//		sel.deselectByIndex(1);
//		Thread.sleep(1000);
//		
//		sel.deselectByValue("bmw");
//		Thread.sleep(1000);
//
//		sel.deselectByVisibleText("Ford");
//		Thread.sleep(1000);
//		
		//Deselect all
		sel.deselectAll();
		Thread.sleep(1000);
        driver.close();
	}

}
