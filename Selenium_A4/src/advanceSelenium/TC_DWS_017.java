package advanceSelenium;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_017  extends BaseClass{
	@Test(groups = "Ad-hoc")
	public void toCheckNewsPage() {
		driver.findElement(By.linkText("SeleniumAA4@gmail.com")).click();
		driver.findElement(By.linkText("News")).click();
		Reporter.log("Naviageted to News page Successfully",true);
	}

}
