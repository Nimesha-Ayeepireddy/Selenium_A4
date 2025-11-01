package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WoodenStreetAssignmentuseTrycatch2 {

	public static void main(String[] args)  {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		for(;;) {
			try {
				driver.findElement(By.xpath("//img[@alt='modal-close-img']")).click();
				break;
			}
			catch(Exception e) {
			
			}
		}
				
		

	}

}
