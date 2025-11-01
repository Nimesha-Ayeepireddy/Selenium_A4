package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_006 extends BasseClass{
	@Test(priority=1)
	public void addproductToCart() {
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']")).click();
		Reporter.log("product add to cart successfully",true);
	}
	@Test(priority=2)
	public void removeProduct() {
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		Reporter.log("product successfully  remove from the cart",true);
	}
	

}
