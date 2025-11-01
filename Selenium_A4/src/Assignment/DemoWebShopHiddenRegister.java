package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopHiddenRegister {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement registerEle = driver.findElement(By.linkText("Register"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", registerEle);
		Thread.sleep(2000);
		WebElement genderEle = driver.findElement(By.id("gender-female"));
		js.executeScript("arguments[0].click()",genderEle);
		Thread.sleep(2000);
		WebElement FirstName = driver.findElement(By.id("FirstName"));
		js.executeScript("arguments[0].value = 'Nimesha'", FirstName);
		Thread.sleep(2000);
		WebElement LastName = driver.findElement(By.id("LastName"));
		js.executeScript("arguments[0].value = 'Reddy'",LastName);
		Thread.sleep(2000);
		WebElement emailEle = driver.findElement(By.id("Email"));
		js.executeScript("arguments[0].value = 'nimeshareddy23@gmail.com'",emailEle);
		Thread.sleep(2000);
		WebElement passWordEle = driver.findElement(By.id("Password"));
		js.executeScript("arguments[0].value = 'nimesha123'",passWordEle);
		Thread.sleep(2000);
		WebElement ConfirmpassWord  = driver.findElement(By.id("ConfirmPassword"));
		js.executeScript("arguments[0].value = 'nimesha123'",ConfirmpassWord);
		Thread.sleep(3000);
		WebElement ClickRegister = driver.findElement(By.id("register-button"));
		js.executeScript("arguments[0].click()", ClickRegister);
		Thread.sleep(4000);
		driver.quit();
		
		
		
		
		
		
				
		

	}

}
