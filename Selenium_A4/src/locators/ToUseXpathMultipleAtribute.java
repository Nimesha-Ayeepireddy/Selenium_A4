package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathMultipleAtribute {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		//Click on login
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		//click on search button
		driver.findElement(By.xpath("//input[@type='submit' and  @value='Search']")).click();
		
		

	}

}
