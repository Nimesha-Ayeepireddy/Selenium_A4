package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetCurrentUrl {
	public static void main(String[]args) {
		
		//Launch
		ChromeDriver driver = new ChromeDriver();
		
		//open an application
		driver.get("https://www.instagram.com/");
		
		//Capture url of the Webpage
		String urlOfTheWebpage = driver.getCurrentUrl();
		System.out.println(urlOfTheWebpage);
	}

}
