package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetWindowHandle {

	public static void main(String[] args) {
		//Launch
		
		ChromeDriver driver = new ChromeDriver();
		//To maximize
		driver.manage().window().maximize();
		//Open application
		driver.get("https://www.facebook.com /");
		 //Capture SessionId
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		

	}

}
