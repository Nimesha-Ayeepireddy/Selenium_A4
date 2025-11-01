package AlertPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class HDFCAlertPopup {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		
		//HandleFrame
		driver.switchTo().frame("login_page");
		
		//Click on continue
		driver.findElement(By.linkText("CONTINUE")).click();
		
		//To handle Alert PopUp
		Alert alertpopup = driver.switchTo().alert();
		System.out.println(alertpopup.getText());
		//alertpopup.accept();
		alertpopup.dismiss();
		
		
	}

}
