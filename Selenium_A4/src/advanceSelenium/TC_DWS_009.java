package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_009 extends BaseClass {
	@Test(groups = "Smoke")
	public void toCheckGiftCardsPage() {
		driver.findElement(By.partialLinkText("Gift Cards")).click();
		Reporter.log("Navigated to Gift Cards page Successfully",true);
	}

}
