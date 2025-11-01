package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WoodenStreetAddToCart3 {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		
		driver.get("https://www.woodenstreet.com/");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(50));
		
		// to Close Register PopUp
		driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
		
		//to Click on Sofa
		WebElement sofaele = driver.findElement(By.xpath("//p[text()='Sofas']"));
		Actions action = new Actions(driver);
		action.moveToElement(sofaele).perform();
		// to click on Sofa options
		driver.findElement(By.xpath("(//span[text()= 'Wooden Sofas'])[1]")).click();
		
		// to click on one product
		driver.findElement(By.xpath("//img[@title='Marriott 3 Seater Wooden Sofa (Honey Irish Cream)']")).click();
		
		//add to cart first product
		WebElement cart1 = driver.findElement(By.xpath("(//button[text()='Add to Cart'])[1]"));
		action.moveToElement(cart1).click(cart1).perform();
		//2nd Product
		WebElement diningele = driver.findElement(By.xpath("//p[text()='Dining & Kitchen']"));
		action.moveToElement(diningele).perform();
		
		//to Click on Product
		driver.findElement(By.xpath("//span[text()='4 Seater Dining Sets']")).click();
		driver.findElement(By.xpath("//img[@title ='Calabria Sheesham Wood 4 Seater Dining Set (Honey Finish)']")).click();
		
		//add to Cart 2nd product
		WebElement cart2 = driver.findElement(By.id("button-cart-buy-now"));
		action.moveToElement(cart2).click(cart2).perform();
		
		// third product
		 WebElement decorele = driver.findElement(By.xpath("(//p[text()='Decor'])[2]"));
		 action.moveToElement(decorele).perform();
		 
		 //click on the Product type
		 driver.findElement(By.xpath("//span[text()='Pendulum Clocks']")).click();
		 
		 //Click on Product
		 driver.findElement(By.xpath("//img[@title='Royal Brown Beautiful Peacock Analog Pendulum Wall Clock']")).click();
		 
		 //add to Cart 3rd product
		 WebElement cart3 = driver.findElement(By.id("button-cart-buy-now"));
		 action.moveToElement(cart3).click(cart3).perform();
		
		
		
		
				
		
		
		

	}

}
