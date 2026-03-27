package Classwork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {

	public static void main(String[] args) throws Exception {

		String expected_title="Demo Web Shop/";  //this expected_title is not matching with actual_url that's why we are getting exception
		
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://demowebshop.tricentis.com/");
       
       String actual_title=driver.getTitle();
       
       System.out.println("current_title:"+actual_title);
       
       if (expected_title.equals(actual_title)) 
       {
    	   System.out.println("Im on expected page");
    	   System.out.println("Im ready to do action ");
		}
       else {
    	   System.out.println("Im not on expected page");
    	   //System.out.println("Im getting some defect ");
    	   driver.close();
    	   throw new Exception("I'm finding some defect");
    	   
       }
       driver.close();
       
	}

}
