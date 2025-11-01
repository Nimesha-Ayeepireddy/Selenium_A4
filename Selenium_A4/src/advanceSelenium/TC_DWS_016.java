package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_016 extends BaseClass {
	@Test(groups= "Functional")
	public void toCheckRecentlyViewedProducts() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("Recently viewed products")).click();
		Reporter.log("Navigated to Recently viewed products",true);
	}

}
