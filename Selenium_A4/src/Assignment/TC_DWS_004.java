package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_004 extends BasseClass {
	@Test
	public void addmultipleproducts() {
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']")).click();
		Reporter.log("books added to cart successfully",true);
		driver.findElement(By.partialLinkText("Computers")).click();
		driver.findElement(By.partialLinkText ("Desktops")).click();
		driver.findElement(By.xpath("//a[text()='Build your own cheap computer']/../..//input[@value='Add to cart']")).click();
		Reporter.log("computer added to the cart Successfully",true);
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	//	String productscount= driver.findElement(By.xpath("//input[@class='qty-input valid']")).getAttribute("value");
		//Reporter.log(productscount, true);
		//Reporter.log("Absorb update value in cart",true);
	}

}
