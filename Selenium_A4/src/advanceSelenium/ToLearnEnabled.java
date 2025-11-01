package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnEnabled {//to skip the paticular
	@Test(enabled = true)
	public void crickbuzz() {//test case
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("crickbuzz got executed", true);//test steps
		driver.quit();
		}
	@Test(enabled = false)
	public void baskinRobbins() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		
		Reporter.log("baskinRobbins got executed", true);
		driver.quit();
	}
	@Test(enabled = false)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Reporter.log("amazon got executed", true);
		driver.quit();
	}

}
