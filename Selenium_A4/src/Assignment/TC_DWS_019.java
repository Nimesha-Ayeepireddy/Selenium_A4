package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_019 extends BasseClass {
	@Test
	public void newproductsToCart() {
		driver.findElement(By.linkText("New products")).click();
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		Reporter.log("it is not add the product to cart it is open details",true);
		driver.findElement(By.id("add-to-wishlist-button-80")).click();
		driver.findElement(By.xpath("//span[text()='Wishlist']")).click();
		Reporter.log("check whether the product is add to Wishlist",true);
		
		
				
	}

}
