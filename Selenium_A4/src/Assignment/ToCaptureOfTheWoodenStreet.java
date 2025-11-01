package Assignment;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ToCaptureOfTheWoodenStreet {

	public static void main(String[] args) {
		ChromeOptions setting = new ChromeOptions();
		setting.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.woodenstreet.com/");
		
		//close popUp
		 driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
		 
		//Capture all The Elements
		List<WebElement> allElements = driver.findElements(By.xpath("//div[@class='style_headermenuContent__Rk11W header']"));
		
		
		for(WebElement label :allElements ) {
			System.out.println(label.getText());
		}

		

		
		
		
		
		

		
		
		
		
		
		
		

	}

}
