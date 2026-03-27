package NotificationPopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import UtilityClass.BaseClass;

public class Notification extends BaseClass{
	
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		
		Robot bot=new Robot();
	    bot.keyPress(KeyEvent.VK_TAB);
	    Thread.sleep(1000);
	    bot.keyPress(KeyEvent.VK_TAB);
	    Thread.sleep(1000);
	    bot.keyPress(KeyEvent.VK_TAB);
	    Thread.sleep(1000);	
	    bot.keyPress(KeyEvent.VK_ENTER);
	    Thread.sleep(1000);		
	    
	    bot.keyPress(KeyEvent.VK_TAB);
	    bot.keyPress(KeyEvent.VK_ENTER);
	    
	    driver.close();




	    
		
		
	}

}
