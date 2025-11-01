package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseIdLocator {

	public static void main(String[] args)throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Enter user name
		driver.findElement(By.id("email")).sendKeys("nimesha@gmail.com");
		Thread.sleep(2000);
		
		//Enter password
		driver.findElement(By.id("pass")).sendKeys("nimesha@123");
		
		

	}

}
