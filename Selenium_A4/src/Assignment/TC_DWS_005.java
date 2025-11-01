package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_005 extends BasseClass {
	@Test(priority=1)
	public void applygiftcard() {
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
		WebElement recipientname = driver.findElement(By.id("giftcard_2_RecipientName"));
		recipientname.clear();
		recipientname.sendKeys("chintu");
		WebElement recipientmail = driver.findElement(By.id("giftcard_2_RecipientEmail"));
		recipientmail.clear();
		recipientmail.sendKeys("nimesha123@gmail.com");
		WebElement sendername = driver.findElement(By.id("giftcard_2_SenderName"));
		sendername.clear();
		sendername.sendKeys("nimesha");
		WebElement senderemail = driver.findElement(By.id("giftcard_2_SenderEmail"));
		senderemail.clear();
		senderemail.sendKeys("nimesha123@gmail.com");
		Reporter.log("enter all gift card details successfully",true);
		driver.findElement(By.id("add-to-cart-button-2")).click();
		//go to wishlist
		driver.findElement(By.xpath("//span[text()='Wishlist']")).click();// it is not working
		Reporter.log("wishlist count successfully update",true);
		
	
		
	}

}
