package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSrcCode {

	public static void main(String[] args) {
		
		//Launch browser
		ChromeDriver driver = new ChromeDriver();
		
		//open zomato
		driver.get("https://www.zomato.com/");
		
		//Capture the src code
		 String srcCode = driver.getPageSource();
		 System.out.println(srcCode);
		 
	

	}

}
