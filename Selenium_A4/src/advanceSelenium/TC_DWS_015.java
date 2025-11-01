package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_015 extends BaseClass {
	@Test(groups = "Functional")
	public void toCheckSitemapPage() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("Sitemap")).click();
		Reporter.log("Navigate to Sitemap page Successfully",true);
	
	}

}
