package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_007 extends BaseClass{
	@Test(groups = "Smoke")
	public void toCheckDigitalDownloadsPage() {
		driver.findElement(By.partialLinkText("Digital downloads")).click();
		Reporter.log("Navigated to Digital Downloads page Successfully", true);
	}

}
