package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_003 extends BaseClass {
	@Test(groups="Integration")
	public void toCheckWishlistPage() {
		driver.findElement(By.linkText("Wishlist")).click();
		Reporter.log("Navigated to Wishlist page Successfully", true);
	}

}
