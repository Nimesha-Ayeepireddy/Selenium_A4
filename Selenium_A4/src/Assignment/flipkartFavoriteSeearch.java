package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkartFavoriteSeearch {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		//Search for Product
		driver.findElement(By.name("q")).sendKeys("Mobiles");
		//Click on Search Button
		driver.findElement(By.xpath("//button[@type='submit']")).click();

}
}
