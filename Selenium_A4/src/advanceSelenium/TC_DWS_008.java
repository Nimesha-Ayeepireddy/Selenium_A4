package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_008 extends BaseClass {
	@Test(groups = "Smoke")
	public void toCheckJewelryPage() {
		driver.findElement(By.partialLinkText("Jewelry")).click();
		Reporter.log("Navigated to Jewelry page Successfully", true);
	}

}
