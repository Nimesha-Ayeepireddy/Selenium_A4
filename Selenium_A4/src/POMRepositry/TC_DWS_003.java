package POMRepositry;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_DWS_003 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//Click on LoginButton
		Homepage hp = new Homepage(driver);
		hp.getLoginLink().click();
		
		//Loginpage Action
		LoginPage lp = new LoginPage(driver);
		lp.getEmailTextfield().sendKeys("nimeshaa890@gmail.com");
		lp.getPasswordTextfield().sendKeys("nimesha@789");
		lp.getLoginButton().click();
		
				
		

	}

}
