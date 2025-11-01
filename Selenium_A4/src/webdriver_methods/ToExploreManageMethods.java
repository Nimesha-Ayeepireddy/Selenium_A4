package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreManageMethods {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com/");
		
		//To maximize
		driver.manage().window().maximize();
		
		Thread.sleep(3000); //pause for 3sec
		
		//To minimize
		driver.manage().window().minimize();
	

	}

}
