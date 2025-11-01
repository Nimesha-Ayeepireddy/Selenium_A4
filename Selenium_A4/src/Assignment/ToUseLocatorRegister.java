package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseLocatorRegister {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//Clicks on register
		driver.findElement(By.linkText("Register")).click();
		//Enter on gender
		driver.findElement(By.id("gender-female")).sendKeys("Female");
		
		
		//Enter on FirstName
		driver.findElement(By.id("FirstName")).sendKeys("Nimesha");
		//Enter on LastName
		driver.findElement(By.id("LastName")).sendKeys("Reddy");
		//Enteron Email
		driver.findElement(By.id("Email")).sendKeys("Nimesha@123gmail.com");
		//enter password
		driver.findElement(By.id("Password")).sendKeys("nimesha123");
		//confirm password
		driver.findElement(By.id("ConfirmPassword")).sendKeys("nimesha123");
		//clicks on registerbutton
		driver.findElement(By.name("register-button")).click();
	
	}
	

}
