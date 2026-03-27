package Classwork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByURL {

	public static void main(String[] args) {

		String expected_url="https://demowebshop.tricentis.com/";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		String actual_url=driver.getCurrentUrl();
		
		System.out.println("current_url:"+actual_url);
		
		if (expected_url.equals(actual_url)) {
			
			System.out.println("I'm in expected page");
			System.out.println("Ready to perform actions");
			
		}
		else {
			
			System.out.println("I'm not in expected page");
			System.out.println("I'm finding some defect");
		}
		driver.close();
	}

}
