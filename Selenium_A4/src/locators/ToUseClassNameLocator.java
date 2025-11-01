package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseClassNameLocator {

	public static void main(String[] args)throws InterruptedException{
    ChromeDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    //compound class name
    //driver.get("https://WwW.facebook.com/");
    //Thread.sleep(3000);
    //driver.findElement(By.ClassName("inputtext_55rl_6luy")).sendkeys("Kiran@gmail.com");
    
    driver.get( "https://demowebshop.tricentis.com/");
    Thread.sleep(3000);
    //Clicks on Log in
    driver.findElement(By.linkText("Log in")).click();
    Thread.sleep(3000);
      //To pass email
    driver.findElement(By.className("email")).sendKeys("nimesha@gmail.com");
     // to pass password
    driver.findElement(By.className("password")).sendKeys("nimesha123");
    
    

	}

}
