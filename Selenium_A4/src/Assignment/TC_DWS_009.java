package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_009 extends BasseClass {
	@Test(priority=1)
	public void selectjewelry() {
		driver.findElement(By.partialLinkText("Jewelry")).click();
		driver.findElement(By.linkText("Create Your Own Jewelry")).click();
		WebElement jewelrydropdown = driver.findElement(By.id("product_attribute_71_9_15"));
		 Select d1 = new Select(jewelrydropdown);
		 d1.selectByValue("46");
		 driver.findElement(By.id("product_attribute_71_10_16")).sendKeys("90cm");
		 driver.findElement(By.id("product_attribute_71_11_17_49")).click();
		 driver.findElement(By.xpath("//input[@value='Email a friend']")).click();
		 WebElement friendmail = driver.findElement(By.id("FriendEmail"));
		 friendmail.clear();
		 friendmail.sendKeys("nimesha12356@gmail.com");
		 WebElement mymail = driver.findElement(By.id("YourEmailAddress"));
		 mymail.clear();
		 mymail.sendKeys("nimesha123@gmail.com");
		 driver.findElement(By.name("send-email")).click();
		 Reporter.log("your message has been send",true);
		 
		
	}

}
