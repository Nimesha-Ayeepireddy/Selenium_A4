package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseNameLocator {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com");
		Thread.sleep(3000);
		
		//Enter user name
		driver.findElement(By.name("username")).sendKeys("Admin123");
		Thread.sleep(3000);
		
		//Enter password
		
		driver.findElement(By.name("password")).sendKeys("admin@123");
				
	}

}
