package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) throws InterruptedException {
		//To launch Empty Browser
		ChromeDriver driver  = new ChromeDriver();
		//to maximize browser
		driver.manage().window().maximize();
		driver.get("https://www.kalkifashion.com/");
		Thread.sleep(3000);
		String titleOfWebpage = driver.getTitle();
		System.out.println(titleOfWebpage);
		driver.close();

	}

}
