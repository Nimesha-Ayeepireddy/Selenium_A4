package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_001 extends BasseClass {
	@Test
	public void tonavigatebooks() {
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.partialLinkText("Over")).click();
		Reporter.log("navigate that books and then validate that relevant Products successfully",true);
		
		
	}

}
