package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_005  extends BaseClass{
	@Test(groups = "Smoke")
	public void toCheckElectronicsPage(){
		driver.findElement(By.partialLinkText("Electronics")).click();
		Reporter.log("Navigated to Electronics Page SuccessFully", true);
		
		
	
		
	}

}
