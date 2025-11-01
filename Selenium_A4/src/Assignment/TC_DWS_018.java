package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_018 extends BasseClass {
	@Test
	public void gotonextPage() {
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();
		driver.findElement(By.linkText("Next")).click();
		Reporter.log("go to the Next page",true);
		driver.findElement(By.linkText("Previous")).click();
		Reporter.log("come back to the previous page",true);
	}

}
  