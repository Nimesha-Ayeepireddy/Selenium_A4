package AlertPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class ToHandlePromptPopUp {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt");
		// Handle Frame
		driver.switchTo().frame("iframeResult");
		
		//To Click on try it
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		
		//To Handle prompt PopUp
		Alert promptPopUp = driver.switchTo().alert();
		 promptPopUp.sendKeys("Chintu");
		 promptPopUp.accept();//ok
		 
		
		
		
		

	}

}
