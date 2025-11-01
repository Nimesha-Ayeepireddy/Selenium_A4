package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_DWS_001 extends BaseClass {
	String expectedData = "Book";
	@Test
	public void toCheckBooksPage() {
		driver.findElement(By.partialLinkText("Books")).click();
		String actualData = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
		//*if(actualData.equals(expectedData)) {
			//Reporter.log("Navigated to Books page Successfully",true);
			
		//}else {
			//Reporter.log("Failed to navigate to Books page",true);
		//}
		//Hard Assert
		Assert.assertEquals(actualData, expectedData);
		//SoftAssert
		/*SoftAssert sa = new SoftAssert();
		sa.assertEquals(actualData, expectedData);
		Reporter.log("Navigated to Books page", true);
		sa.assertAll();*/		
		
		
	}
	

}
