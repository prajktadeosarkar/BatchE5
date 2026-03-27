package PopUp;

	
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


import UtilityClass.BaseClass;

	public class OpenAllLinks extends BaseClass{

		public static void main(String[] args) throws InterruptedException {
			
			String exp_url = "https://x.com/nopCommerce";
			String facebook = "https://www.facebook.com/nopCommerce";
			String google ="https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
			String youtube ="https://www.youtube.com/user/nopCommerce";
			preCondition();
			
			String parentHandle = driver.getWindowHandle();
			Thread.sleep(2000);
			
			Actions act = new Actions(driver);
			
			act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
			Thread.sleep(2000);
			
			List<WebElement> ecommers_links = driver.findElements(By.xpath("//a[@target='_blank']"));
			
			for(WebElement web : ecommers_links)
			{
				web.click();
				Thread.sleep(1000);
			}
			
			Set<String> childHandles = driver.getWindowHandles();
			
			System.out.println(childHandles);
			
			for(String str : childHandles)
			{
				driver.switchTo().window(str);
				String url = driver.getCurrentUrl();
				
				if(exp_url.equals(url))
				{
					Thread.sleep(5000);
					driver.findElement(By.xpath("//span[text()='Create account']")).click();
					Thread.sleep(5000);
				}
				else if(facebook.equals(url))
				{
					Thread.sleep(5000);
					driver.findElement(By.xpath("//span[text()='Create new account']")).click();
					Thread.sleep(5000);
				}
				else if(google.equals(url)) {
					Thread.sleep(5000);
					driver.findElement(By.xpath("//a[contains(text(),'Subscribe')]")).click();
					Thread.sleep(5000);
				}
				else if(youtube.equals(url))
				{
					Thread.sleep(5000);
					driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Bmw gs1250");
					Thread.sleep(2000);
					driver.findElement(By.xpath("//button[@title='Search']")).click();
				}
					
				
			}
			
			Thread.sleep(2000);
			driver.close();

				
			}

		}




