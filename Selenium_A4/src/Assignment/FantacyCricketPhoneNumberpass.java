package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class FantacyCricketPhoneNumberpass {

	public static void main(String[] args) {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.dream11.com/fantasy-cricket");
	driver.findElement(By.xpath("//input[@placeholder='Enter Mobile Number']")).sendKeys("7815834086");
	driver.findElement(By.id("regUser")).click();
	

	}

}		
