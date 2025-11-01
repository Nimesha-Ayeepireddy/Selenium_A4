package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseCssSelector {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//click on register
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value='F']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[data-val-required='First name is required.']")).sendKeys("Nimeshaa");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[data-val-required='Last name is required.']")).sendKeys("Reddy");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[data-val-required='Email is required.']")).sendKeys("nimeshaaReddy234@gmail.com");
		driver.findElement(By.cssSelector("input[data-val-length-min='6']")).sendKeys("nimesha124");
		driver.findElement(By.cssSelector("input[data-val-equalto-other='*.Password']")).sendKeys("nimesha124");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[value='Register']")).click();
		
		
		
		
	

	}

}
