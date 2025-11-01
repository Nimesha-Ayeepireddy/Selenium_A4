package webdriver_methods;

import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreManage {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.flipkart.com/");
		Thread.sleep(3000);
		
		
		
		//To maximize
		//driver.manage().window().maximize();
		
		Options opt = driver.manage();
		Window win = opt.window();
		win.maximize();
		

	}

}
