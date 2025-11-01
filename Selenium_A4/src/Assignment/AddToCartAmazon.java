package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCartAmazon {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		WebElement searchBar=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchBar.sendKeys("Apple iPhone 14");
		WebElement buttonSearch=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		 buttonSearch.click();
		 driver.findElement(By.linkText("Apple iPhone 14 (256 GB) - Midnight"));
	
		 WebElement addToCart=driver.findElement(By.xpath("//button[@id='a-autoid-1-announce']"));
		 addToCart.click();
		 Thread.sleep(2000);
		 
		/* WebElement searchBar1=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		 searchBar1.sendKeys("laptops under 50k");
		 WebElement buttonSearch2=driver.findElement(By.id("//input[@id='nav-search-submit-button']"));
		 buttonSearch2.click();
		 driver.findElement(By.linkText("HP 15, AMD Ryzen 7 5825U (16GB DDR4, 512GB SSD) FHD, Anti-Glare, Micro-Edge,15.6''/39.6cm, Win11, M365(1yr)* Office24, Silver, 1.59kg, fc0476AU, Radeon Graphics, FHD Camera w/Shutter, Backlit Laptop"));
		 WebElement addToCart2=driver.findElement(By.xpath("//button[@id='a-autoid-1-announce']"));
		 addToCart2.click();*/
		
		
		
		
	

	}

}
