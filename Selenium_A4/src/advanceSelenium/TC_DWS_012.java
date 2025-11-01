package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_012 extends BaseClass{
	@Test(groups = "Integration")
	public void toCheckNewsLetterSubscribe() {
		driver.findElement(By.id("newsletter-email")).sendKeys("SeleniumAA4@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		Reporter.log("Successfully Subscribe the NewsLetter",true);
	}

}
