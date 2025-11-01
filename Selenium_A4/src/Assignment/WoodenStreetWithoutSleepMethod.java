package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WoodenStreetWithoutSleepMethod {

	public static void main(String[] args) {
	 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		try {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			WebElement closeBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='modal-close-img']")));
			closeBtn.click();
			System.out.println("Closed successfully.");
			
			
			
		}catch(Exception e) {
			System.out.println("already closed");
		}		
		

	}

}
