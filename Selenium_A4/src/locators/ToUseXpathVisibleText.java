package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathVisibleText {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 
		 Thread.sleep(3000);
		 
		 //click on login button
		 driver.findElement(By.linkText("Log in")).click();
		 Thread.sleep(3000);
		 //click on login button
		 driver.findElement(By.xpath("//input[@value='Log in']")).click();
		 Thread.sleep(2000);
		 //Capture error msg
	       String errorMsg =  driver.findElement(By.xpath("//span[contains(text(),' unsuccessful')]")).getText();
	       System.out.println(errorMsg);
	       driver.quit();
		
		

	}

}
