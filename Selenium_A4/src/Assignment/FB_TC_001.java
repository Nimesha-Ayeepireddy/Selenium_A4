package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FB_TC_001 {

	public static void main(String[] args) {
		String expectedLoginPageTitle = "Facebook – log in or sign up";
		String expectedUsername = "nimesha@gmail.com";
		String expectedPassword = "nimesha@123";
		
		// Step1: Open the browser
		WebDriver driver = new ChromeDriver();
		System.out.println("Browser got Launched");
		driver.manage().window().maximize();
		System.out.println("Browser got maximized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// Step2:Enter the URl
		driver.get("https://www.facebook.com/");
		String actualLoginPageTitle = driver.getTitle();
		if(actualLoginPageTitle.equals(expectedLoginPageTitle)) {
			System.out.println("Successfully Navigated to Facebook Login page");
			
		}else {
			System.out.println("Failed to Navigate to Facebook login Page");
		}
		
		//Step3: Enter the Username
		WebElement UsernameTextfield = driver.findElement(By.id("email"));
		UsernameTextfield.clear();
		UsernameTextfield.sendKeys(expectedUsername);
		String actualUsername = UsernameTextfield.getAttribute("value");
		if(actualUsername.equals(expectedUsername)) {
			System.out.println("UsernameTextfield Successfully accepted the data");
		}else {
			System.out.println("UsernameTextfield failed to accept the data");
		}
		//Step4: Enter the Password
		WebElement passwordTextfield = driver.findElement(By.id("pass"));
		passwordTextfield.clear();
		passwordTextfield.sendKeys(expectedPassword);
		String actualPassword = passwordTextfield.getAttribute("value");
		if(actualPassword.equals(expectedPassword)) {
			System.out.println("PasswordTextfield Successfully Accepted the Data");
		}else {
			System.out.println("PasswordTextfield Failed to Accept the Data");
		}
		// Step5: Click on Login Button
		WebElement loginButton = driver.findElement(By.name("login"));
		loginButton.click();
		System.out.println("Successfully Navigated  to Facebook Home Page");
		
		//Step 6: Close The Browser
		System.out.println("Browser got Closed");
		driver.quit();
		
		
		
	
		
		
		
		

	}

}
