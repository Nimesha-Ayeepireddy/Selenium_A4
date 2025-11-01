package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_013 extends BaseClass {
	@Test(groups = "Integration")
	public void toCheckBlogPage() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("Blog")).click();
		Reporter.log("Navigated to Blog page Successfully", true);
	}

}
