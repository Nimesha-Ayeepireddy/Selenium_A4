package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.actitime.com/free-online-trial");
		Thread.sleep(3000);
		
		//Enter first name
		driver.findElement(By.id("FirstName")).sendKeys("Nimesha");
		Thread.sleep(2000);
		
		//Enter Last name
		driver.findElement(By.id("LastName")).sendKeys("Reddy");
		Thread.sleep(2000);
		
		//Enter email id
		driver.findElement(By.id("Email")).sendKeys("nimesha@123gmail.com");
		Thread.sleep(2000);
		
		//Enter company
		driver.findElement(By.id("Company")).sendKeys("Tcs");
		
	}
	
}
