package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_011 extends BasseClass {
	@Test
	public void wishlistToShoppingCart() {
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		driver.findElement(By.linkText("50's Rockabilly Polka Dot Top JR Plus Size")).click();
		WebElement sizedropdown = driver.findElement(By.id("product_attribute_5_7_1"));
		Select d1 = new Select(sizedropdown);
		d1.selectByVisibleText("3X");
		driver.findElement(By.id("add-to-wishlist-button-5")).click();
		Reporter.log("Product Successfully added to the Wishlist",true);
		driver.findElement(By.xpath("//span[text()='Wishlist']")).click();
		driver.findElement(By.name("addtocart")).click();
		driver.findElement(By.name("addtocartbutton")).click();
		String expecteddata = "Shopping cart";
		String actualdata = driver.findElement(By.xpath("//span[text()='Shopping cart']")).getText();
		Assert.assertEquals(actualdata, expecteddata);
		Reporter.log("Successfully navigate to the addcart from Wishlist",true);
		
		
	}
	
}
