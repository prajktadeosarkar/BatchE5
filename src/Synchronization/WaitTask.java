package Synchronization;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitTask{

	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.navigate().to("https://omayo.blogspot.com/");
		WebElement text = driver.findElement(By.xpath("//div[contains(text(),'This text is displayed after 10 seconds of wait.')]"));
		Actions act=new Actions(driver);
		act.moveToElement(text);
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'This text is displayed after 10 seconds of wait.')]")));
		System.out.println(text.getText());
		driver.navigate().refresh();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("alert2")));
		driver.findElement(By.id("alert2")).click();
		Alert alt = driver.switchTo().alert();
		alt.accept();
		driver.quit();

		
	}
}