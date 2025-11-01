package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_018 extends BaseClass {
	@Test(groups = "Ad-hoc")
	public void toCheckAwesomePage() {
		driver.findElement(By.linkText("awesome")).click();
		Reporter.log("Navigated to Products Tagged with 'awesome' page Successfully",true);
	}

}
