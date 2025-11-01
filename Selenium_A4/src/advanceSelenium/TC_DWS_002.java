package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_002 extends BaseClass{
	@Test(groups="Functional")
	public void toCheckShopCartPage() {
		driver.findElement(By.linkText("Shopping cart")).click();
		Reporter.log("Navigated to Shopping Cart Successfully", true);
		driver.findElement(By.name("updatecart")).click();
		Reporter.log("items got Updated Successfully",true);
		
	}

}
