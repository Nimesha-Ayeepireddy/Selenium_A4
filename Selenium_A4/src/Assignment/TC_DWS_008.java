package Assignment;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_008 extends BasseClass {
	
	@Test
	public void searchbar() {
		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@class='button-1 search-box-button']")).click();
		String expectedresult="Search";
		String actualresult = driver.findElement(By.xpath("//h1[text()='Search']")).getText();
		if(expectedresult.equals(actualresult)) {
			Reporter.log("Search page got  opened Successfully",true);
		}
		else {
			Reporter.log("Failed to navigate to the search page",true);
		}
		Reporter.log("No products were found that matched your criteria",true);
			
	}

}
