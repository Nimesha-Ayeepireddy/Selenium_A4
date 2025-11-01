package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_020 extends BaseClass {
	@Test(groups= "Ad-hoc")
	public void toCheckShoesPage() {
		driver.findElement(By.linkText("shoes")).click();
		Reporter.log("Navigated to Products Tagged With 'Shoes' page Successfully",true);
	}

}
