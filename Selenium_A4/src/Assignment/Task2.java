package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.californiaburrito.in/");
		 String urlOfWebpage = driver.getCurrentUrl();
		 System.out.println(urlOfWebpage);
		 driver.close();

	}

}
