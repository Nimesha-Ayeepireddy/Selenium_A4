package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_004 extends BaseClass{
	@Test(groups="Smoke")
	public void toCheckComputersPage() {
		driver.findElement(By.partialLinkText("Computers")).click();
		Reporter.log("Navigated to Computers page Successfully",true);
	}

}
