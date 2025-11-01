package JavaScriptExecutor;

import java.time.Duration;
//Scroll By

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ToPerformWindowScrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//driver.get("https://www.selenium.dev/downloads/");
		//Thread.sleep(2000);
		
		//To perform Scrolling or scrollBy(intx,inty)
		JavascriptExecutor js =(JavascriptExecutor) driver;
		/*js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,500)");*/
		
		//scrollTo(intx,inty)
		/*
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,800)");
		*/
		
		//sctollIntoView(boolean)
		driver.get("https://www.worldometers.info/geography/flags-of-the-world/");
		//Indian flag
		WebElement indianFlag = driver.findElement(By.xpath("//img[@alt='India']"));
		//scroll to element
		js.executeScript("arguments[0].scrollIntoView(true)",indianFlag);// we can  use false also
		Thread.sleep(3000);
		
		
		
	

	}

}
