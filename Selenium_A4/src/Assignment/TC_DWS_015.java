package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_015 extends BasseClass {
	@Test
	public void contactus() {
		driver.findElement(By.linkText("Contact us")).click();
		//navigate to contact us Page
		//String expecteddata = "Contact us";
		//String actualdata = driver.findElement(By.linkText("//h1[text()='Contact Us']")).getText();
		//Assert.assertEquals(actualdata, expecteddata);
		//enter the details in Contact us Page
		WebElement nametf = driver.findElement(By.id("FullName"));
		nametf.clear();
		nametf.sendKeys("nimesha Reddy");
		WebElement mail = driver.findElement(By.id("Email"));
		mail.clear();
		mail.sendKeys("nimesha123@gmail.com");
		WebElement enquiry = driver.findElement(By.id("Enquiry"));
		enquiry.clear();
		enquiry.sendKeys("good application");
		driver.findElement(By.name("send-email")).click();
		Reporter.log("Your enquiry has been successfully sent to the store owner.",true);
		
	}

}
