package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ToHandleDisableElement {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		
		//To click on Locked element
		driver.findElement(By.linkText("jdk-17.0.16_linux-aarch64_bin.tar.gz")).click();
		WebElement disabledElement = driver.findElement(By.linkText("Download jdk-17.0.16_linux-aarch64_bin.tar.gz"));
		
		//To Handle Disabled Element
	    JavascriptExecutor js =  (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click()", disabledElement);
		
		

	}

}
