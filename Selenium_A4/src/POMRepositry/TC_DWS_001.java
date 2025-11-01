package POMRepositry;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_DWS_001 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//Click on Register
		Homepage hp = new Homepage(driver);
		hp.getRegisterLink().click();
		
		RegisterPage rp = new RegisterPage(driver);
		rp.getGender().click();
		rp.getFirstname().sendKeys("Nimesha");
		rp.getLastname().sendKeys("Reddy");
		rp.getEmail().sendKeys("nimeshaa890@gmail.com");
		rp.getPassword().sendKeys("nimesha@789");
		rp.getConfirmpassword().sendKeys("nimesha@789");
		rp.getRegisterButton().click();
		
 
		

	}

}
