package Assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://barbequenation.com/");
		Thread.sleep(3000);
		String SessionId = driver.getSessionId().toString();
		System.out.println(SessionId);
		String urlOfWebpage = driver.getCurrentUrl();
		System.out.println(urlOfWebpage);
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		  Point position=driver.manage().window().getPosition();
		System.out.println(position);
		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
