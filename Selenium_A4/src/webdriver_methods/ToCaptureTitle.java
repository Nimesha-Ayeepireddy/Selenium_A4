package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureTitle {

	public static void main(String[] args) {
		
		//Launch Browser
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://online.kfc.co.in/");
		
		//To Capture Title
		String titleOfTheWebpage = driver.getTitle();
		System.out.println(titleOfTheWebpage);
		

	}

}
