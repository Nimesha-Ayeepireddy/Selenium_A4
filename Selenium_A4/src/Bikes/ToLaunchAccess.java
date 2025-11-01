package Bikes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchAccess {
	
	@Test(groups = "integration")
	public void access() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.suzukimotorcycle.co.in/product-details/all-new-access-125-bluetooth-enabled");
		Reporter.log("Access got Executed", true);
		driver.quit();
	}

}
