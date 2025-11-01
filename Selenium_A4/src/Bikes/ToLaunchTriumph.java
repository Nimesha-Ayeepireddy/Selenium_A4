package Bikes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchTriumph {
	@Test(groups = "System")
	public void access() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.triumphmotorcycles.in/");
		Reporter.log("Triumph  got Executed", true);
		driver.quit();
	}


}
