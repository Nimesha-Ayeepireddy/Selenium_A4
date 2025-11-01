package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Tc_DWS_011 extends BaseClass{
	@Test(groups = "Integration")
	public void toCheckNewProductsPage() {
		driver.findElement(By.linkText("New products")).click();
		Reporter.log("Navigated to New Products Page Successfully",true);
	}

}
