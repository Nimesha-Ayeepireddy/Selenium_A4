package AlertPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleChildWindowPopUp {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.dream11.com/");
		
		//capture ParentId
		String parentId = driver.getWindowHandle();
		
		//Click on about
		driver.findElement(By.linkText("About")).click();
		
		//Capture all ids
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		
		for(String id : allIds ) {
			driver.switchTo().window(id);
		}
		
		//click on dream Responsibility
		driver.findElement(By.linkText("Dream Responsibly")).click();
		
		
		
		
		
		
				
		

	}

}
