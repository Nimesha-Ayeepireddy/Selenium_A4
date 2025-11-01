package Bikes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchHayabusa {
	@Test(groups = "integration")
	public void access() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.suzukimotorcycle.co.in/product-details/hayabusa");
		Reporter.log("Hayabusa got Executed", true);
		driver.quit();
	}

}
