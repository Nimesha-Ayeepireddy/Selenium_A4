package Bikes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchHarley {
	
	@Test(groups = "Smoke")
	public void access() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.harley-davidson.com/in/en/index.html");
		Reporter.log("Harley got Executed", true);
		driver.quit();
	}


}
