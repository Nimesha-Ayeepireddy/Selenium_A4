package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_016  extends BasseClass{
	@Test(priority=1)
	public void addproductTowishli() {
		driver.findElement(By.partialLinkText("Jewelry")).click();
		driver.findElement(By.linkText("Black & White Diamond Heart")).click();
		driver.findElement(By.id("add-to-cart-button-14")).click();
		Reporter.log("Successfully product added to the cart",true);
		
		
		
	}
	@Test(priority=2)
	public void removeproductfromWishlist() {
		driver.findElement(By.xpath("//span[text()='Wishlist']")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		Reporter.log("product remove from the Wishlist",true);
		
	}

}
