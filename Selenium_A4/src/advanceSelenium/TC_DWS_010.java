package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_010 extends BaseClass{
	
	@Test(groups="Integration")
	public void toCheckAddAddress() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("Addresses")).click();
		Reporter.log("Navigated to Address page Successfully", true);
		driver.findElement(By.xpath("//input[@value='Add new']")).click();
		Reporter.log("My account-Add new address page got opened",true);
		
	}

}
