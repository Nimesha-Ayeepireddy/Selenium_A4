package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnInvocationCountAndThreadpoolsize {
	
	@Test(invocationCount = 3, threadPoolSize = 3)
	public void crickbuzz() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("crickbuzz got executed", true);
		driver.quit();
		}
	@Test(invocationCount = 5, threadPoolSize = 2)
	public void baskinRobbins() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		
		Reporter.log("baskinRobbins got executed", true);
		driver.quit();
	}
	@Test(invocationCount = 2, threadPoolSize = 4)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Reporter.log("amazon got executed", true);
		driver.quit();
	}


}
