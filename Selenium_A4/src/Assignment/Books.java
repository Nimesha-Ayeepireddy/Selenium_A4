package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Books {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		 //click on books
		driver.findElement(By.linkText("Books")).click();
		Thread.sleep(1000);
		driver.findElement(By.linkText("Computing and Internet")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(1000);
		//click on shopping cart
		// class name= To use xpath By visible text 
		
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

	}

}
