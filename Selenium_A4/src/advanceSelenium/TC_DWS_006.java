package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TC_DWS_006  extends BaseClass{
	@Test(groups= "Smoke")
	public void toCheckApparelAndShoes() {
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
	}
	

}


