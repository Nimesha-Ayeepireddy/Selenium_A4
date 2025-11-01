package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_014  extends BaseClass{
	@Test(groups = "Integration")
	public void toCheckContactUsPage() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("Contact us")).click();
		Reporter.log("Navigated to Contact Us Successfully",true);
	}

}
