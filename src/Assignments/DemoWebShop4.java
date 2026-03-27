package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div[1]/ul/li[1]/a")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[2]/div[2]/div[1]/div[2]/input[1]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[2]/div[2]/div[2]/input[1]")).sendKeys("Prajkta");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[2]/div[2]/div[3]/input[1]")).sendKeys("Deosarkar");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[2]/div[2]/div[4]/input[1]")).sendKeys("prajktadeosarkar28@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[3]/div[2]/div[1]/input")).sendKeys("prajj1428");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[3]/div[2]/div[2]/input")).sendKeys("prajj1428");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form[1]/div/div[2]/div[4]/input")).click();
		Thread.sleep(3000);
		driver.close();

	}

}
