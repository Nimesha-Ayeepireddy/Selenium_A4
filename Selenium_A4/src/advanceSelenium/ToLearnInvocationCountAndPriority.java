package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnInvocationCountAndPriority {
	
	@Test(invocationCount = 0, priority = 2)
	public void crickbuzz() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("crickbuzz got executed", true);
		driver.quit();
		}
	@Test(invocationCount = 1, priority = -4)
	public void baskinRobbins() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		
		Reporter.log("baskinRobbins got executed", true);
		driver.quit();
	}
	@Test( priority = -1)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Reporter.log("amazon got executed", true);
		driver.quit();
	}

}


