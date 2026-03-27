package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MulipleSelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("file:///C:/Users/Prajkta%20Deosarkar/Downloads/demo.html");
		
		Thread.sleep(2000);
		WebElement singleSelect=driver.findElement(By.id("standard_cars"));
		Select sel=new Select(singleSelect);
		sel.selectByIndex(2);
		Thread.sleep(2000);
		if (sel.isMultiple()) {
			System.out.println("It is multiple select dropdown menu..");
			sel.deselectByIndex(2);
		} else {
			System.out.println("it is single select dropdown menu");
			System.out.println("deselect cant't be performed");
		}
		Thread.sleep(2000);
		driver.close();
		
	}

}
