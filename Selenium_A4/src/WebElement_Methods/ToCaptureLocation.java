package WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureLocation {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		
		//To capture the Location
		Point position = driver.findElement(By.xpath("//button[@type='submit']")).getLocation();
		System.out.println(position);
		System.out.println(position.getX());
		System.out.println(position.getY());
		
		
		

	}

}
