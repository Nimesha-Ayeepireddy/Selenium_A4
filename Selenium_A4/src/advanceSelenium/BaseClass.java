package advanceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	String expectedHomepageTitle = "Demo Web Shop";
	@Parameters("browser")
	@BeforeClass
	public void toLaunch(String bname) {
		if(bname.equals("chrome")) {
		driver = new ChromeDriver();
		}else if(bname.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if(bname.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		Reporter.log("Browser got launched", true);
		driver.manage().window().maximize();
		Reporter.log("Browser got maximized", true);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	@BeforeMethod
    public void toLogin() {
		driver.get("https://demowebshop.tricentis.com/");
		String actualHomePageTitle = driver.getTitle();
		if(actualHomePageTitle.equals(expectedHomepageTitle)) {
			Reporter.log("Navigated to Demo Web Shop", true);
		}else {
			Reporter.log("Failed to navigate to Demo Web Shop", true);
		}
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("selenium666@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("selenium@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Reporter.log("Logged In to Demo Web Shop Successfully",true);
		
	}
	@AfterMethod
	public void toLogout() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("Logged out from Demo Web Shop Successfully", true);
	}
	@AfterClass
	public void toClose() {
		Reporter.log("Browser got closed Successfully", true);
		driver.quit();
	}
	

}
