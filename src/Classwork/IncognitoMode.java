package Classwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IncognitoMode {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		//options.addArguments("--incognito");//there are many commands like --headless(runs in backscreen)
		options.addArguments("--headless");
		WebDriver driver=new ChromeDriver(options);//if you did not connect through argument it will open in the normal browser
		System.out.println("open the browser");
		driver.manage().window().maximize();
		driver.get("https://yesmovies-to.to/");
		Thread.sleep(2000);
		
		WebElement homepage=driver.findElement(By.xpath("//a[@rel='nofollow']"));
		System.out.println("text in YesMovies : "+homepage.getText());
		Thread.sleep(2000);
		
		driver.close();
		System.out.println("close the browser");
		
	}

}
