package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_019 extends BaseClass{
	@Test(groups= "Ad-hoc")
	public void toCheckCameraPage() {
		driver.findElement(By.linkText("camera")).click();
		Reporter.log("Navigated to Products Tagged With 'Camera' Page Successfully", true);
	}

}
