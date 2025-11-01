package AlertPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleConfirmationPopup {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://licindia.in/");
		//To Close modal
		driver.findElement(By.xpath("//button[text()='Close']")).click();
		
		//To click on login
		driver.findElement(By.partialLinkText("Login")).click();
		
		//To Handle Confirmation popup
		Alert confirmationPopup = driver.switchTo().alert();
		System.out.println(confirmationPopup.getText());
		//confirmationPopup.accept();//OK button
		
		confirmationPopup.dismiss();//Cancel button
		
		
		
		
		

		

	}

}
