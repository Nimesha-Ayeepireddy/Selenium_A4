package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BasseClass {
	public WebDriver driver;
	String expectedHomePageTitle = "Demo Web Shop";
	@BeforeClass
	public void toLaunch() {
		driver = new ChromeDriver();
		Reporter.log("browser got Launched",true);
		driver.manage().window().maximize();
		Reporter.log("browser got maximized",true);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	}
	@BeforeMethod
	public void toLogin() {
		driver.get("https://demowebshop.tricentis.com/");
		String actualhomepagetitle = driver.getTitle();
		if(actualhomepagetitle.equals(expectedHomePageTitle)) {
			Reporter.log("navigate to demo Web shop Successfully",true);
			
		}else {
			Reporter.log("failed to navigate to an demo web shop",true);
		}
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("selenium666@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("selenium@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Reporter.log("logged in demo Web shop successfully",false);
	}
	@AfterMethod
	public void toLogout() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("logged out from demo Webshop Successfully", true);
	}
	@AfterClass
	public void toClose() {
		Reporter.log("browser got closed Successfully",true);
		driver.quit();
	}
	

}
