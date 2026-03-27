package CrossBrowserTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DifferentBrowser {
		
		public static WebDriver driver=null;
		
public static void differentEnvironment() throws InterruptedException {
		String browser="firefox";
		
		if (browser.equals("chrome")) {
			ChromeDriver driver=new ChromeDriver();
			Thread.sleep(2000);
			driver.close();
			
		}
		else if (browser.equals("edge")) {
			EdgeDriver driver=new EdgeDriver();
			Thread.sleep(2000);
			driver.close();
			
		}
		else if (browser.equals("firefox")) {
			FirefoxDriver driver=new FirefoxDriver();
			Thread.sleep(2000);
			driver.close();
			
		}
		else if (browser.equals("safari")) {
			SafariDriver driver=new SafariDriver();
			Thread.sleep(2000);
			driver.close();
			
		}
		else if (browser.equals("internetexplorer")) {
			InternetExplorerDriver driver=new InternetExplorerDriver();
			Thread.sleep(2000);
			driver.close();
			
		}
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		differentEnvironment();
		
	}

}
