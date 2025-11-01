package AlertPopUps;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToAvoidAuthenticationPopUp {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();//Cross Browser Testing
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//avoid authenticationPopUp
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		

	}

}
