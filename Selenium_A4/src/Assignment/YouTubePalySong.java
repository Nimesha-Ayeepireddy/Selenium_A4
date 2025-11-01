package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubePalySong {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://youtube.com/");
		Thread.sleep(3000);
		driver.findElement(By.name("search_query")).sendKeys("RCB Anthem 2025");
		Thread.sleep(3000);
		//click on search button
		driver.findElement(By.xpath("//div[@role='listbox']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//video[@data-no-fullscreen='true']")).click();
		
		
		

	}

}
