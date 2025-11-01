package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ToDeclareImplicitWait {

	public static void main(String[] args) {
		ChromeOptions setting = new ChromeOptions();
		setting.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.woodenstreet.com/");
		
		//close popup
		driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
		
		
		
		

	}

}
