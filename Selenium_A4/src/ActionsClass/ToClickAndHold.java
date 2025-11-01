package ActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToClickAndHold {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://yonobusiness.sbi/yonobusinesslogin");
		driver.findElement(By.id("userName")).sendKeys("Type20500");
		driver.findElement(By.id("password")).sendKeys("789375297");
		//Thread.sleep(2000);
		
		WebElement eyecon= driver.findElement(By.xpath("//img[@src='assets/img/Revamp/icon_eye_close.svg']"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(eyecon));
		
		// to use Actions Class
		Actions actions = new Actions(driver);
		
		actions.clickAndHold(eyecon).perform();
				
				
				
				
				
				
				
				
				
				
		
		
	

	}

}
